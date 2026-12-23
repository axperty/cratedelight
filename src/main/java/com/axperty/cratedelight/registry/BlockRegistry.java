package com.axperty.cratedelight.registry;

import com.axperty.cratedelight.CrateDelight;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class BlockRegistry {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, CrateDelight.MOD_ID);

    // Carrot Crate
    public static final RegistryObject<Block> CARROT_CRATE = BLOCKS.register("carrot_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).setId(BLOCKS.key("carrot_crate"))));

    // Potato Crate
    public static final RegistryObject<Block> POTATO_CRATE = BLOCKS.register("potato_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).setId(BLOCKS.key("potato_crate"))));

    // Poisonous Potato Crate
    public static final RegistryObject<Block> POISONOUS_POTATO_CRATE = BLOCKS.register("poisonous_potato_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).setId(BLOCKS.key("poisonous_potato_crate"))));

    // Beetroot Crate
    public static final RegistryObject<Block> BEETROOT_CRATE = BLOCKS.register("beetroot_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).setId(BLOCKS.key("beetroot_crate"))));

    // Apple Crate
    public static final RegistryObject<Block> APPLE_CRATE = BLOCKS.register("apple_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).setId(BLOCKS.key("apple_crate"))));

    // Berry Crate
    public static final RegistryObject<Block> BERRY_CRATE = BLOCKS.register("berry_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).setId(BLOCKS.key("berry_crate"))));

    // Glow Berry Crate
    public static final RegistryObject<Block> GLOWBERRY_CRATE = BLOCKS.register("glowberry_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).setId(BLOCKS.key("glowberry_crate")).lightLevel((state) -> 13)));

    // Egg Crate
    public static final RegistryObject<Block> EGG_CRATE = BLOCKS.register("egg_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).setId(BLOCKS.key("egg_crate"))));

    // Brown Egg Crate
    public static final RegistryObject<Block> BROWN_EGG_CRATE = BLOCKS.register("brown_egg_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).setId(BLOCKS.key("brown_egg_crate"))));

    // Blue Egg Crate
    public static final RegistryObject<Block> BLUE_EGG_CRATE = BLOCKS.register("blue_egg_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).setId(BLOCKS.key("blue_egg_crate"))));

    // Salmon Crate
    public static final RegistryObject<Block> SALMON_CRATE = BLOCKS.register("salmon_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).setId(BLOCKS.key("salmon_crate"))));

    // Cod Crate
    public static final RegistryObject<Block> COD_CRATE = BLOCKS.register("cod_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).setId(BLOCKS.key("cod_crate"))));

    // Pufferfish Crate
    public static final RegistryObject<Block> PUFFERFISH_CRATE = BLOCKS.register("pufferfish_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).setId(BLOCKS.key("pufferfish_crate"))));

    // Tropical Fish Crate
    public static final RegistryObject<Block> TROPICAL_FISH_CRATE = BLOCKS.register("tropical_fish_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).setId(BLOCKS.key("tropical_fish_crate"))));

    // Red Mushroom Crate
    public static final RegistryObject<Block> RED_MUSHROOM_CRATE = BLOCKS.register("red_mushroom_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).setId(BLOCKS.key("red_mushroom_crate"))));

    // Brown Mushroom Crate
    public static final RegistryObject<Block> BROWN_MUSHROOM_CRATE = BLOCKS.register("brown_mushroom_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).setId(BLOCKS.key("brown_mushroom_crate"))));

    // Golden Carrot Crate
    public static final RegistryObject<Block> GOLDEN_CARROT_CRATE = BLOCKS.register("golden_carrot_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).setId(BLOCKS.key("golden_carrot_crate"))));

    // Golden Apple Crate
    public static final RegistryObject<Block> GOLDEN_APPLE_CRATE = BLOCKS.register("golden_apple_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).setId(BLOCKS.key("golden_apple_crate"))));

    // Bread Bag
    public static final RegistryObject<Block> BREAD_BAG = BLOCKS.register("bread_bag",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white()).setId(BLOCKS.key("bread_bag"))));

    // Cookie Bag
    public static final RegistryObject<Block> COOKIE_BAG = BLOCKS.register("cookie_bag",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white()).setId(BLOCKS.key("cookie_bag"))));

    // Cocoa Beans Bag
    public static final RegistryObject<Block> COCOABEANS_BAG = BLOCKS.register("cocoabeans_bag",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white()).setId(BLOCKS.key("cocoabeans_bag"))));

    // Sugar Bag
    public static final RegistryObject<Block> SUGAR_BAG = BLOCKS.register("sugar_bag",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white()).setId(BLOCKS.key("sugar_bag"))));

    // Gunpowder Bag
    public static final RegistryObject<Block> GUNPOWDER_BAG = BLOCKS.register("gunpowder_bag",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white()).setId(BLOCKS.key("gunpowder_bag"))));

    // Leaf Litter Bag
    public static final RegistryObject<Block> LEAF_LITTER_BAG = BLOCKS.register("leaf_litter_bag",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white()).setId(BLOCKS.key("leaf_litter_bag"))));

    // Wheat Seeds Bag
    public static final RegistryObject<Block> WHEAT_SEEDS_BAG = BLOCKS.register("wheat_seeds_bag",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white()).setId(BLOCKS.key("wheat_seeds_bag"))));

    // Pumpkin Seeds Bag
    public static final RegistryObject<Block> PUMPKIN_SEEDS_BAG = BLOCKS.register("pumpkin_seeds_bag",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white()).setId(BLOCKS.key("pumpkin_seeds_bag"))));

    // Melon Seeds Bag
    public static final RegistryObject<Block> MELON_SEEDS_BAG = BLOCKS.register("melon_seeds_bag",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white()).setId(BLOCKS.key("melon_seeds_bag"))));

    // Beetroot Seeds Bag
    public static final RegistryObject<Block> BEETROOT_SEEDS_BAG = BLOCKS.register("beetroot_seeds_bag",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white()).setId(BLOCKS.key("beetroot_seeds_bag"))));
}