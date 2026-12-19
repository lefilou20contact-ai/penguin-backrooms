package com.filou.projectnull;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public final class MainActivity extends Activity {
    private static final String PREFS = "project_null_settings";
    private static final String TOPIC_KEY = "ntfy_topic";
    private EditText topicInput;
    private TextView status;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);

        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(24), dp(28), dp(24), dp(24));
        page.setBackgroundColor(0xFF101214);

        TextView title = new TextView(this);
        title.setText("PROJECT: NULL");
        title.setTextColor(0xFFF2F0E8);
        title.setTextSize(27);
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        page.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("COMPANION • ANDROID");
        subtitle.setTextColor(0xFFB7B09B);
        subtitle.setTextSize(12);
        subtitle.setPadding(0, dp(4), 0, dp(22));
        page.addView(subtitle);

        TextView explanation = new TextView(this);
        explanation.setText("Cette application prépare la liaison avec le mod Minecraft. Elle n'accède pas à tes fichiers et ne contrôle pas ton téléphone.");
        explanation.setTextColor(0xFFE0DED6);
        explanation.setTextSize(15);
        page.addView(explanation);

        TextView label = new TextView(this);
        label.setText("Sujet ntfy personnel");
        label.setTextColor(0xFFF2F0E8);
        label.setTextSize(14);
        label.setPadding(0, dp(24), 0, dp(8));
        page.addView(label);

        topicInput = new EditText(this);
        topicInput.setSingleLine(true);
        topicInput.setHint("https://ntfy.sh/mon-sujet");
        topicInput.setTextColor(0xFFFFFFFF);
        topicInput.setHintTextColor(0xFF888888);
        topicInput.setText(prefs.getString(TOPIC_KEY, ""));
        page.addView(topicInput);

        Button save = button("Enregistrer le sujet");
        page.addView(save);
        save.setOnClickListener(v -> {
            String value = topicInput.getText().toString().trim();
            if (!isAllowedTopic(value)) {
                showStatus("Adresse refusée : utilise uniquement https://ntfy.sh/ avec un sujet simple.");
                return;
            }
            prefs.edit().putString(TOPIC_KEY, value).apply();
            showStatus("Sujet enregistré sur cet appareil.");
        });

        Button open = button("Ouvrir les notifications");
        page.addView(open);
        open.setOnClickListener(v -> {
            String value = topicInput.getText().toString().trim();
            if (!isAllowedTopic(value)) {
                showStatus("Enregistre d'abord une adresse ntfy.sh valide.");
                return;
            }
            prefs.edit().putString(TOPIC_KEY, value).apply();
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(value));
            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(intent);
            } else {
                showStatus("Aucune application ou page compatible n'est disponible.");
            }
        });

        status = new TextView(this);
        status.setTextColor(0xFFB7D7C2);
        status.setTextSize(13);
        status.setPadding(0, dp(18), 0, dp(12));
        page.addView(status);

        TextView note = new TextView(this);
        note.setText("Important : cette première version sert à configurer et ouvrir ton sujet de notifications. Le service de notifications intégré à l'application sera ajouté après validation du protocole. Les notifications restent désactivées tant que tu ne les actives pas dans le mod.");
        note.setTextColor(0xFFAAA9A3);
        note.setTextSize(12);
        note.setPadding(0, dp(18), 0, 0);
        page.addView(note);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(page);
        setContentView(scroll);
    }

    private Button button(String text) {
        Button button = new Button(this);
        button.setText(text);
        button.setAllCaps(false);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        params.topMargin = dp(12);
        button.setLayoutParams(params);
        return button;
    }

    private boolean isAllowedTopic(String value) {
        try {
            Uri uri = Uri.parse(value);
            String path = uri.getPath();
            return "https".equals(uri.getScheme())
                    && "ntfy.sh".equals(uri.getHost())
                    && uri.getUserInfo() == null
                    && uri.getQuery() == null
                    && uri.getFragment() == null
                    && path != null
                    && path.matches("/[A-Za-z0-9_-]{1,64}/?");
        } catch (RuntimeException ignored) {
            return false;
        }
    }

    private void showStatus(String message) {
        status.setText(message);
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
