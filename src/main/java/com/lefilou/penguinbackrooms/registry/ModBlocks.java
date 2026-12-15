package com.lefilou.penguinbackrooms.registry;

import com.lefilou.penguinbackrooms.PenguinBackrooms;
import com.lefilou.penguinbackrooms.world.BackroomsPortalBlock;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public final class ModBlocks {
	public static final Block MOQUETTE_HUMIDE = register("moquette_humide", new Block(BlockBehaviour.Properties.of()
			.mapColor(MapColor.COLOR_YELLOW).strength(0.6F).sound(SoundType.GRASS)));
	public static final Block PAPIER_PEINT = register("papier_peint", new Block(BlockBehaviour.Properties.of()
			.mapColor(MapColor.COLOR_YELLOW).strength(1.0F).sound(SoundType.WOOD)));
	public static final Block PAPIER_PEINT_SOMBRE = register("papier_peint_sombre", new Block(BlockBehaviour.Properties.of()
			.mapColor(MapColor.COLOR_BROWN).strength(1.0F).sound(SoundType.WOOD)));
	public static final Block DALLE_PLAFOND = register("dalle_plafond", new Block(BlockBehaviour.Properties.of()
			.mapColor(MapColor.COLOR_LIGHT_GRAY).strength(0.5F).sound(SoundType.WOOL)));
	public static final Block LUMINAIRE = register("luminaire", new Block(BlockBehaviour.Properties.of()
			.mapColor(MapColor.COLOR_LIGHT_GRAY).strength(0.3F).sound(SoundType.METAL)
			.lightLevel(state -> 15)));
	public static final Block BETON_MAGASIN = register("beton_magasin", new Block(BlockBehaviour.Properties.of()
			.mapColor(MapColor.COLOR_GRAY).strength(2.0F, 6.0F).sound(SoundType.STONE)));
	public static final Block PORTAIL_BACKROOMS = register("portail_backrooms", new BackroomsPortalBlock(BlockBehaviour.Properties.of()
			.mapColor(MapColor.COLOR_BLACK).strength(-1.0F, 3600000.0F).sound(SoundType.METAL)
			.noCollision().noOcclusion()));

	private static Block register(String name, Block block) {
		return Registry.register(BuiltInRegistries.BLOCK, PenguinBackrooms.id(name), block);
	}

	public static void init() {
	}

	private ModBlocks() {
	}
}
