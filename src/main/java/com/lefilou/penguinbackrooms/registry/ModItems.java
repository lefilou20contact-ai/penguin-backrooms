package com.lefilou.penguinbackrooms.registry;

import com.lefilou.penguinbackrooms.PenguinBackrooms;
import com.lefilou.penguinbackrooms.item.BackroomsTicketItem;
import com.lefilou.penguinbackrooms.item.PenguinEggItem;
import com.lefilou.penguinbackrooms.world.BackroomsPortalBlock;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

public final class ModItems {
	public static final Item MOQUETTE_HUMIDE = registerBlockItem("moquette_humide", ModBlocks.MOQUETTE_HUMIDE);
	public static final Item PAPIER_PEINT = registerBlockItem("papier_peint", ModBlocks.PAPIER_PEINT);
	public static final Item PAPIER_PEINT_SOMBRE = registerBlockItem("papier_peint_sombre", ModBlocks.PAPIER_PEINT_SOMBRE);
	public static final Item DALLE_PLAFOND = registerBlockItem("dalle_plafond", ModBlocks.DALLE_PLAFOND);
	public static final Item LUMINAIRE = registerBlockItem("luminaire", ModBlocks.LUMINAIRE);
	public static final Item BETON_MAGASIN = registerBlockItem("beton_magasin", ModBlocks.BETON_MAGASIN);
	public static final Item TICKET_BACKROOMS = register("ticket_backrooms", new BackroomsTicketItem(new Item.Properties()));
	public static final Item OEUF_PINGOUIN = register("oeuf_pingouin", new PenguinEggItem(new Item.Properties()));

	private static Item registerBlockItem(String name, net.minecraft.world.level.block.Block block) {
		return register(name, new BlockItem(block, new Item.Properties()));
	}

	private static Item register(String name, Item item) {
		return Registry.register(BuiltInRegistries.ITEM, PenguinBackrooms.id(name), item);
	}

	public static void init() {
	}

	private ModItems() {
	}
}
