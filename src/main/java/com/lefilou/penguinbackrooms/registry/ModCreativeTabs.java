package com.lefilou.penguinbackrooms.registry;

import com.lefilou.penguinbackrooms.PenguinBackrooms;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public final class ModCreativeTabs {
	public static void init() {
		ResourceKey<CreativeModeTab> key = ResourceKey.create(Registries.CREATIVE_MODE_TAB, PenguinBackrooms.id("main"));
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, key, CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
				.title(Component.translatable("itemGroup.penguin_backrooms"))
				.icon(() -> new ItemStack(ModItems.TICKET_BACKROOMS))
				.displayItems((parameters, output) -> {
					output.accept(ModItems.TICKET_BACKROOMS);
					output.accept(ModItems.OEUF_PINGOUIN);
					output.accept(ModItems.MOQUETTE_HUMIDE);
					output.accept(ModItems.PAPIER_PEINT);
					output.accept(ModItems.PAPIER_PEINT_SOMBRE);
					output.accept(ModItems.DALLE_PLAFOND);
					output.accept(ModItems.LUMINAIRE);
					output.accept(ModItems.BETON_MAGASIN);
				})
				.build());
	}

	private ModCreativeTabs() {
	}
}
