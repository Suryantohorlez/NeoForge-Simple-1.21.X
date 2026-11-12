package net.hioenurs.simplemod.block;

import net.hioenurs.simplemod.SimpleMod;
import net.hioenurs.simplemod.block.custom.*;
import net.hioenurs.simplemod.block.custom.MudBlock;
import net.hioenurs.simplemod.block.mockblocks.*;
import net.hioenurs.simplemod.item.ModItems;
import net.hioenurs.simplemod.worldgen.tree.ModTreeGrowers;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(SimpleMod.MODID);

    public static final DeferredBlock<ChimneyBlock> CHIMNEY_BLOCK = registerBlock("chimney_block",
            () -> new ChimneyBlock(BlockBehaviour.Properties.of().destroyTime(2.0f).sound(SoundType.STONE), 1));

    //bismuth
    public static final DeferredBlock<Block> BISMUTH_BLOCK = registerBlock("bismuth_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final DeferredBlock<StairBlock> BISMUTH_STAIRS = registerBlock("bismuth_stairs",
            () -> new StairBlock(ModBlocks.BISMUTH_BLOCK.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> BISMUTH_SLAB = registerBlock("bismuth_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<PressurePlateBlock> BISMUTH_PRESSURE_PLATE = registerBlock(
            "bismuth_pressure_plate",
            () -> new PressurePlateBlock(BlockSetType.IRON, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<ButtonBlock> BISMUTH_BUTTON = registerBlock("bismuth_button",
            () -> new ButtonBlock(BlockSetType.IRON, 20, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops().noCollission()));

    public static final DeferredBlock<FenceBlock> BISMUTH_FENCE = registerBlock("bismuth_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<FenceGateBlock> BISMUTH_FENCE_GATE = registerBlock("bismuth_fence_gate",
            () -> new FenceGateBlock(WoodType.ACACIA, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<WallBlock> BISMUTH_WALL = registerBlock("bismuth_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<DoorBlock> BISMUTH_DOOR = registerBlock("bismuth_door",
            () -> new DoorBlock(BlockSetType.IRON, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops().noOcclusion()));

    public static final DeferredBlock<TrapDoorBlock> BISMUTH_TRAPDOOR = registerBlock("bismuth_trapdoor",
            () -> new TrapDoorBlock(BlockSetType.IRON, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops().noOcclusion()));

    public static final DeferredBlock<Block> BISMUTH_LAMP = registerBlock("bismuth_lamp",
            () -> new LampBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()
                    .lightLevel(state -> state.getValue(LampBlock.CLICKED) ? 15 : 0)));

    //mithril

    //Custom Tree
    public static final DeferredBlock<Block> MALUS_LOG = registerBlock("malus_log",
            () -> new ModTreeBlocks(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG),
                    ModBlocks.MALUS_LOG, ModBlocks.MALUS_STRIPPED_LOG,
                    ModBlocks.MALUS_WOOD, ModBlocks.MALUS_STRIPPED_WOOD));
    public static final DeferredBlock<Block> MALUS_STRIPPED_LOG = registerBlock("stripped_malus_log",
           () -> new ModTreeBlocks(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD),
                   ModBlocks.MALUS_LOG, ModBlocks.MALUS_STRIPPED_LOG,
                   ModBlocks.MALUS_WOOD, ModBlocks.MALUS_STRIPPED_WOOD));
    public static final DeferredBlock<Block> MALUS_WOOD = registerBlock("malus_wood",
            () -> new ModTreeBlocks(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG),
                    ModBlocks.MALUS_LOG, ModBlocks.MALUS_STRIPPED_LOG,
                    ModBlocks.MALUS_WOOD, ModBlocks.MALUS_STRIPPED_WOOD));
    public static final DeferredBlock<Block> MALUS_STRIPPED_WOOD = registerBlock("stripped_malus_wood",
            () -> new ModTreeBlocks(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD),
                    ModBlocks.MALUS_LOG, ModBlocks.MALUS_STRIPPED_LOG,
                    ModBlocks.MALUS_WOOD, ModBlocks.MALUS_STRIPPED_WOOD));

    public static final DeferredBlock<LeavesBlock> RED_MALUS_LEAVES = registerBlock("red_malus_leaves",
            () -> new FruitLeaves(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES), 2,
                    List.of(() -> Items.APPLE, ModItems.GREEN_APPLE, ModItems.YELLOW_APPLE, ModItems.HALF_APPLE,
                            ModItems.CIDER_APPLE), 0));
    public static final DeferredBlock<LeavesBlock> GREEN_MALUS_LEAVES = registerBlock("green_malus_leaves",
            () -> new FruitLeaves(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES), 2,
                    List.of(() -> Items.APPLE, ModItems.GREEN_APPLE, ModItems.YELLOW_APPLE, ModItems.HALF_APPLE,
                            ModItems.CIDER_APPLE), 1));
    public static final DeferredBlock<LeavesBlock> YELLOW_MALUS_LEAVES = registerBlock("yellow_malus_leaves",
            () -> new FruitLeaves(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES), 2,
                    List.of(() -> Items.APPLE, ModItems.GREEN_APPLE, ModItems.YELLOW_APPLE, ModItems.HALF_APPLE,
                            ModItems.CIDER_APPLE), 2));
    public static final DeferredBlock<LeavesBlock> HALF_MALUS_LEAVES = registerBlock("half_malus_leaves",
            () -> new FruitLeaves(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES), 2,
                    List.of(() ->Items.APPLE, ModItems.GREEN_APPLE, ModItems.YELLOW_APPLE, ModItems.HALF_APPLE,
                            ModItems.CIDER_APPLE), 3));
    public static final DeferredBlock<LeavesBlock> CIDER_MALUS_LEAVES = registerBlock("cider_malus_leaves",
            () -> new FruitLeaves(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES), 2,
                    List.of(() ->Items.APPLE, ModItems.GREEN_APPLE, ModItems.YELLOW_APPLE, ModItems.HALF_APPLE,
                            ModItems.CIDER_APPLE), 4));

    public static final DeferredBlock<Block> RED_MALUS_SAPLING = registerBlock("red_malus_sapling",
            () -> new SaplingBlock(ModTreeGrowers.RED_MALUS, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)));

    public static final DeferredBlock<Block> YELLOW_MALUS_SAPLING = registerBlock("yellow_malus_sapling",
            () -> new SaplingBlock(ModTreeGrowers.YELLOW_MALUS, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)));

    public static final DeferredBlock<Block> GREEN_MALUS_SAPLING = registerBlock("green_malus_sapling",
            () -> new SaplingBlock(ModTreeGrowers.GREEN_MALUS, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)));

    public static final DeferredBlock<Block> HALF_MALUS_SAPLING = registerBlock("half_malus_sapling",
            () -> new SaplingBlock(ModTreeGrowers.HALF_MALUS, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)));

    public static final DeferredBlock<Block> CIDER_MALUS_SAPLING = registerBlock("cider_malus_sapling",
            () -> new SaplingBlock(ModTreeGrowers.CIDER_MALUS, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)));

    //millenaire
    //mock blocks
    public static final DeferredBlock<Block> MOCK_PANEL = registerBlock("mock_panel",
            () -> new MockPanel(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> MOCK_BLOCK_MAIN_CHEST = registerBlock("mock_block_main_chest",
            () -> new MockBlockMainChest());

    public static final DeferredBlock<Block> MOCK_LOCKED_CHEST = registerBlock("mock_locked_chest",
            () -> new MockLockedChest(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> MOCK_PATH_POS = registerBlock("mock_path_pos",
            () -> new MockPosMarker(MockPosMarker.Type.PATH_START_POS, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> MOCK_SLEEP_POS = registerBlock("mock_sleep_pos",
            () -> new MockPosMarker(MockPosMarker.Type.SLEEPING_POS, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> MOCK_TRADE_POS = registerBlock("mock_trade_pos",
            () -> new MockPosMarker(MockPosMarker.Type.SELLING_POS, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> MOCK_DEFEND_POS = registerBlock("mock_defend_pos",
            () -> new MockPosMarker(MockPosMarker.Type.DEFENDING_POS, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> MOCK_CRAFT_POS = registerBlock("mock_craft_pos",
            () -> new MockPosMarker(MockPosMarker.Type.CRAFTING_POS, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> MOCK_SHELTER_POS = registerBlock("mock_shelter_pos",
            () -> new MockPosMarker(MockPosMarker.Type.SHELTER_POS, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> MOCK_LEISURE_POS = registerBlock("mock_leisure_pos",
            () -> new MockPosMarker(MockPosMarker.Type.LEISURE_POS, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> MOCK_STALL_POS = registerBlock("mock_stall_pos",
            () -> new MockPosMarker(MockPosMarker.Type.STALL, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> MOCK_DRY_POS = registerBlock("mock_dry_pos",
            () -> new MockPosMarker(MockPosMarker.Type.BRICK_SPOT, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> MOCK_HEAL_POS = registerBlock("mock_heal_pos",
            () -> new MockPosMarker(MockPosMarker.Type.HEALING_SPOT, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> MOCK_FISH_POS = registerBlock("mock_fish_pos",
            () -> new MockPosMarker(MockPosMarker.Type.FISHING_SPOT, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
                    .strength(4f).requiresCorrectToolForDrops()));


    // Recreates the Thatch Bed (4 pixels high)
    public static final DeferredBlock<Block> THATCH_BED = BLOCKS.register("thatch_bed",
            () -> new BlockMillBed(4, BlockBehaviour.Properties.of()
                    .destroyTime(1.0F)
                    .noOcclusion()
            ));

    // Recreates the Charpoy Bed (Also 4 pixels high, but leaves room if you want to experiment with 3 or 5 later!)
    public static final DeferredBlock<Block> CHARPOY_BED = BLOCKS.register("charpoy_bed",
            () -> new BlockMillBed(4, BlockBehaviour.Properties.of()
                    .destroyTime(1.0F)
                    .noOcclusion()
            ));

    public static final DeferredBlock<Block> PANEL = registerBlock("panel",
            () -> new PanelBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<DirtPathBlock> DIRT_PATH_BRICK = registerBlock("dirt_path_brick",
            () -> new ModPathBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT_PATH)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<DirtPathBlock> DIRT_PATH_GRAVEL = registerBlock("dirt_path_gravel",
            () -> new ModPathBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT_PATH)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<DirtPathBlock> DIRT_PATH_GRAVEL_STONE = registerBlock("dirt_path_gravel_stone",
            () -> new ModPathBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT_PATH)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<DirtPathBlock> DIRT_PATH_MILL_DIRT = registerBlock("dirt_path_mill_dirt",
            () -> new ModPathBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT_PATH)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<DirtPathBlock> DIRT_PATH_SANDSTONE = registerBlock("dirt_path_sandstone",
            () -> new ModPathBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT_PATH)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<DirtPathBlock> DIRT_PATH_SNOW = registerBlock("dirt_path_snow",
            () -> new ModPathBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT_PATH)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<DirtPathBlock> DIRT_PATH_STONE = registerBlock("dirt_path_stone",
            () -> new ModPathBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT_PATH)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> DIRT_PATH_BRICK_SLAB = registerBlock("dirt_path_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT_PATH)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> DIRT_PATH_GRAVEL_SLAB = registerBlock("dirt_path_gravel_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT_PATH)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> DIRT_PATH_GRAVEL_STONE_SLAB = registerBlock("dirt_path_gravel_stone_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT_PATH)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> DIRT_PATH_MILL_DIRT_SLAB = registerBlock("dirt_path_mill_dirt_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT_PATH)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> DIRT_PATH_SANDSTONE_SLAB =registerBlock("dirt_path_sandstone_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT_PATH)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> DIRT_PATH_SNOW_SLAB = registerBlock("dirt_path_snow_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT_PATH)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> DIRT_PATH_STONE_SLAB = registerBlock("dirt_path_stone_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT_PATH)
                    .strength(4f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> PLAIN_TIMBER_FRAME = registerBlock("plain_timber_frame",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.WOOD)));

    public static final DeferredBlock<StairBlock> TIMBER_FRAME_STAIRS = registerBlock("timber_frame_stairs",
            () -> new StairBlock(ModBlocks.PLAIN_TIMBER_FRAME.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> TIMBER_FRAME_SLAB = registerBlock("timber_frame_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> CROSS_TIMBER_FRAME = registerBlock("cross_timber_frame",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> THATCH = registerBlock("thatch",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.GRASS)));

    public static final DeferredBlock<StairBlock> THATCH_STAIRS = registerBlock("thatch_stairs",
            () -> new StairBlock(ModBlocks.PLAIN_TIMBER_FRAME.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> THATCH_SLAB = registerBlock("thatch_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> GOLD_ORNAMENT = registerBlock("gold_ornament",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.LANTERN)));

    public static final DeferredBlock<Block> BYZANTINE_MOSAIC = registerBlock("byzantine_mosaic",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<Block> BYZANTINE_FRESCO = registerBlock("byzantine_fresco",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<Block> LIGHT_BLUE_CONCRETE_BRICK = registerBlock(
            "light_blue_concrete_brick",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<Block> LIGHT_BLUE_CHISELED_CONCRETE = registerBlock(
            "light_blue_chiseled_concrete",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<Block> MILL_DIRT_WALL = registerBlock("mill_dirt_wall",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<Block> SILVER_PAINTED_BRICK = registerBlock("silver_painted_brick",
            () -> new ColoredBricks(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS), DyeColor.LIGHT_GRAY));

    public static final DeferredBlock<Block> SILVER_DECORATED_BRICK = registerBlock("silver_decorated_brick",
            () -> new BlockPaintedBricks(DyeColor.LIGHT_GRAY));

    public static final DeferredBlock<WallBlock> SILVER_PAINTED_WALL = registerBlock("silver_painted_wall",
            () -> new ColoredWall(DyeColor.LIGHT_GRAY,BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<StairBlock> SILVER_PAINTED_STAIRS = registerBlock("silver_painted_stairs",
            () -> new ColoredStairs(DyeColor.LIGHT_GRAY, ModBlocks.SILVER_PAINTED_BRICK.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> SILVER_PAINTED_SLAB = registerBlock("silver_painted_slab",
            () -> new ColoredSlab(DyeColor.LIGHT_GRAY, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> RED_PAINTED_BRICK = registerBlock("red_painted_brick",
            () -> new ColoredBricks(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS), DyeColor.RED));

    public static final DeferredBlock<Block> RED_DECORATED_BRICK = registerBlock("red_decorated_brick",
            () -> new BlockPaintedBricks(DyeColor.RED));

    public static final DeferredBlock<WallBlock> RED_PAINTED_WALL = registerBlock("red_painted_wall",
            () -> new ColoredWall(DyeColor.RED, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<StairBlock> RED_PAINTED_STAIRS = registerBlock("red_painted_stairs",
            () -> new ColoredStairs(DyeColor.RED, ModBlocks.RED_PAINTED_BRICK.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> RED_PAINTED_SLAB = registerBlock("red_painted_slab",
            () -> new ColoredSlab(DyeColor.RED, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> WHITE_PAINTED_BRICK = registerBlock("white_painted_brick",
            () -> new ColoredBricks(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS), DyeColor.WHITE));

    public static final DeferredBlock<Block> WHITE_DECORATED_BRICK = registerBlock("white_decorated_brick",
            () -> new BlockPaintedBricks(DyeColor.WHITE));

    public static final DeferredBlock<WallBlock> WHITE_PAINTED_WALL = registerBlock("white_painted_wall",
            () -> new ColoredWall(DyeColor.WHITE, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<StairBlock> WHITE_PAINTED_STAIRS = registerBlock("white_painted_stairs",
            () -> new ColoredStairs(DyeColor.WHITE, ModBlocks.WHITE_PAINTED_BRICK.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> WHITE_PAINTED_SLAB = registerBlock("white_painted_slab",
            () -> new ColoredSlab(DyeColor.WHITE, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> CYAN_PAINTED_BRICK = registerBlock("cyan_painted_brick",
            () -> new ColoredBricks(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS), DyeColor.CYAN));

    public static final DeferredBlock<Block> CYAN_DECORATED_BRICK = registerBlock("cyan_decorated_brick",
            () -> new BlockPaintedBricks(DyeColor.CYAN));

    public static final DeferredBlock<WallBlock> CYAN_PAINTED_WALL = registerBlock("cyan_painted_wall",
            () -> new ColoredWall(DyeColor.CYAN, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<StairBlock> CYAN_PAINTED_STAIRS = registerBlock("cyan_painted_stairs",
            () -> new ColoredStairs(DyeColor.CYAN, ModBlocks.CYAN_PAINTED_BRICK.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> CYAN_PAINTED_SLAB = registerBlock("cyan_painted_slab",
            () -> new ColoredSlab(DyeColor.CYAN, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> BLACK_PAINTED_BRICK = registerBlock("black_painted_brick",
            () -> new ColoredBricks(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS), DyeColor.BLACK));

    public static final DeferredBlock<Block> BLACK_DECORATED_BRICK = registerBlock("black_decorated_brick",
            () -> new BlockPaintedBricks(DyeColor.BLACK));

    public static final DeferredBlock<WallBlock> BLACK_PAINTED_WALL = registerBlock("black_painted_wall",
            () -> new ColoredWall(DyeColor.BLACK, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<StairBlock> BLACK_PAINTED_STAIRS = registerBlock("black_painted_stairs",
            () -> new ColoredStairs(DyeColor.BLACK, ModBlocks.BLACK_PAINTED_BRICK.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> BLACK_PAINTED_SLAB = registerBlock("black_painted_slab",
            () -> new ColoredSlab(DyeColor.BLACK, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> YELLOW_PAINTED_BRICK = registerBlock("yellow_painted_brick",
            () -> new ColoredBricks(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS), DyeColor.YELLOW));

    public static final DeferredBlock<Block> YELLOW_DECORATED_BRICK = registerBlock("yellow_decorated_brick",
            () -> new BlockPaintedBricks(DyeColor.YELLOW));

    public static final DeferredBlock<WallBlock> YELLOW_PAINTED_WALL = registerBlock("yellow_painted_wall",
            () -> new ColoredWall(DyeColor.YELLOW, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<StairBlock> YELLOW_PAINTED_STAIRS = registerBlock("yellow_painted_stairs",
            () -> new ColoredStairs(DyeColor.YELLOW, ModBlocks.YELLOW_PAINTED_BRICK.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> YELLOW_PAINTED_SLAB = registerBlock("yellow_painted_slab",
            () -> new ColoredSlab(DyeColor.YELLOW, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> GREEN_PAINTED_BRICK = registerBlock("green_painted_brick",
            () -> new ColoredBricks(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS), DyeColor.GREEN));

    public static final DeferredBlock<Block> GREEN_DECORATED_BRICK = registerBlock("green_decorated_brick",
            () -> new BlockPaintedBricks(DyeColor.GREEN));

    public static final DeferredBlock<WallBlock> GREEN_PAINTED_WALL = registerBlock("green_painted_wall",
            () -> new ColoredWall(DyeColor.GREEN, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<StairBlock> GREEN_PAINTED_STAIRS = registerBlock("green_painted_stairs",
            () -> new ColoredStairs(DyeColor.GREEN, ModBlocks.GREEN_PAINTED_BRICK.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> GREEN_PAINTED_SLAB = registerBlock("green_painted_slab",
            () -> new ColoredSlab(DyeColor.GREEN, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> BROWN_PAINTED_BRICK = registerBlock("brown_painted_brick",
            () -> new ColoredBricks(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS), DyeColor.BROWN));

    public static final DeferredBlock<Block> BROWN_DECORATED_BRICK = registerBlock("brown_decorated_brick",
            () -> new BlockPaintedBricks(DyeColor.BROWN));

    public static final DeferredBlock<WallBlock> BROWN_PAINTED_WALL = registerBlock("brown_painted_wall",
            () -> new ColoredWall(DyeColor.BROWN, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<StairBlock> BROWN_PAINTED_STAIRS = registerBlock("brown_painted_stairs",
            () -> new ColoredStairs(DyeColor.BROWN, ModBlocks.BROWN_PAINTED_BRICK.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> BROWN_PAINTED_SLAB = registerBlock("brown_painted_slab",
            () -> new ColoredSlab(DyeColor.BROWN, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> LIGHT_BLUE_PAINTED_BRICK = registerBlock(
            "light_blue_painted_brick",
            () -> new ColoredBricks(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS), DyeColor.LIGHT_BLUE));

    public static final DeferredBlock<Block> LIGHT_BLUE_DECORATED_BRICK = registerBlock(
            "light_blue_decorated_brick",
            () -> new BlockPaintedBricks(DyeColor.LIGHT_BLUE));

    public static final DeferredBlock<WallBlock> LIGHT_BLUE_PAINTED_WALL = registerBlock(
            "light_blue_painted_wall",
            () -> new ColoredWall(DyeColor.LIGHT_BLUE, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<StairBlock> LIGHT_BLUE_PAINTED_STAIRS = registerBlock(
            "light_blue_painted_stairs",
            () -> new ColoredStairs(DyeColor.LIGHT_BLUE, ModBlocks.LIGHT_BLUE_PAINTED_BRICK.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> LIGHT_BLUE_PAINTED_SLAB = registerBlock("light_blue_painted_slab",
            () -> new ColoredSlab(DyeColor.LIGHT_BLUE, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> PINK_PAINTED_BRICK = registerBlock("pink_painted_brick",
            () -> new ColoredBricks(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS), DyeColor.PINK));

    public static final DeferredBlock<Block> PINK_DECORATED_BRICK = registerBlock("pink_decorated_brick",
            () -> new BlockPaintedBricks(DyeColor.PINK));

    public static final DeferredBlock<WallBlock> PINK_PAINTED_WALL = registerBlock("pink_painted_wall",
            () -> new ColoredWall(DyeColor.PINK, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<StairBlock> PINK_PAINTED_STAIRS = registerBlock("pink_painted_stairs",
            () -> new ColoredStairs(DyeColor.PINK, ModBlocks.PINK_PAINTED_BRICK.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> PINK_PAINTED_SLAB = registerBlock("pink_painted_slab",
            () -> new ColoredSlab(DyeColor.PINK, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> GRAY_PAINTED_BRICK = registerBlock("gray_painted_brick",
            () -> new ColoredBricks(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS), DyeColor.GRAY));

    public static final DeferredBlock<Block> GRAY_DECORATED_BRICK = registerBlock("gray_decorated_brick",
            () -> new BlockPaintedBricks(DyeColor.GRAY));

    public static final DeferredBlock<WallBlock> GRAY_PAINTED_WALL = registerBlock("gray_painted_wall",
            () -> new ColoredWall(DyeColor.GRAY, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<StairBlock> GRAY_PAINTED_STAIRS = registerBlock("gray_painted_stairs",
            () -> new ColoredStairs(DyeColor.GRAY, ModBlocks.GRAY_PAINTED_BRICK.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> GRAY_PAINTED_SLAB = registerBlock("gray_painted_slab",
            () -> new ColoredSlab(DyeColor.GRAY, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> BLUE_PAINTED_BRICK = registerBlock("blue_painted_brick",
            () -> new ColoredBricks(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS), DyeColor.BLUE));

    public static final DeferredBlock<Block> BLUE_DECORATED_BRICK = registerBlock("blue_decorated_brick",
            () -> new BlockPaintedBricks(DyeColor.BLUE));

    public static final DeferredBlock<WallBlock> BLUE_PAINTED_WALL = registerBlock("blue_painted_wall",
            () -> new ColoredWall(DyeColor.BLUE, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<StairBlock> BLUE_PAINTED_STAIRS = registerBlock("blue_painted_stairs",
            () -> new ColoredStairs(DyeColor.BLUE, ModBlocks.BLUE_PAINTED_BRICK.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> BLUE_PAINTED_SLAB = registerBlock("blue_painted_slab",
            () -> new ColoredSlab(DyeColor.BLUE, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> ORANGE_PAINTED_BRICK = registerBlock("orange_painted_brick",
            () -> new ColoredBricks(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS), DyeColor.ORANGE));

    public static final DeferredBlock<Block> ORANGE_DECORATED_BRICK = registerBlock("orange_decorated_brick",
            () -> new BlockPaintedBricks(DyeColor.ORANGE));

    public static final DeferredBlock<WallBlock> ORANGE_PAINTED_WALL = registerBlock("orange_painted_wall",
            () -> new ColoredWall(DyeColor.ORANGE, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<StairBlock> ORANGE_PAINTED_STAIRS = registerBlock("orange_painted_stairs",
            () -> new ColoredStairs(DyeColor.ORANGE, ModBlocks.ORANGE_PAINTED_BRICK.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> ORANGE_PAINTED_SLAB = registerBlock("orange_painted_slab",
            () -> new ColoredSlab(DyeColor.ORANGE, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> LIME_PAINTED_BRICK = registerBlock("lime_painted_brick",
            () -> new ColoredBricks(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS), DyeColor.LIME));

    public static final DeferredBlock<Block> LIME_DECORATED_BRICK = registerBlock("lime_decorated_brick",
            () -> new BlockPaintedBricks(DyeColor.LIME));

    public static final DeferredBlock<WallBlock> LIME_PAINTED_WALL = registerBlock("lime_painted_wall",
            () -> new ColoredWall(DyeColor.LIME, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<StairBlock> LIME_PAINTED_STAIRS = registerBlock("lime_painted_stairs",
            () -> new ColoredStairs(DyeColor.LIME, ModBlocks.LIME_PAINTED_BRICK.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> LIME_PAINTED_SLAB = registerBlock("lime_painted_slab",
            () -> new ColoredSlab(DyeColor.LIME, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> PURPLE_PAINTED_BRICK = registerBlock("purple_painted_brick",
            () -> new ColoredBricks(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS), DyeColor.PURPLE));

    public static final DeferredBlock<Block> PURPLE_DECORATED_BRICK = registerBlock("purple_decorated_brick",
            () -> new BlockPaintedBricks(DyeColor.PURPLE));

    public static final DeferredBlock<WallBlock> PURPLE_PAINTED_WALL = registerBlock("purple_painted_wall",
            () -> new ColoredWall(DyeColor.PURPLE, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<StairBlock> PURPLE_PAINTED_STAIRS = registerBlock("purple_painted_stairs",
            () -> new ColoredStairs(DyeColor.PURPLE, ModBlocks.PURPLE_PAINTED_BRICK.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> PURPLE_PAINTED_SLAB = registerBlock("purple_painted_slab",
            () -> new ColoredSlab(DyeColor.PURPLE, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> MAGENTA_PAINTED_BRICK = registerBlock("magenta_painted_brick",
            () -> new ColoredBricks(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS), DyeColor.MAGENTA));

    public static final DeferredBlock<Block> MAGENTA_DECORATED_BRICK = registerBlock("magenta_decorated_brick",
            () -> new BlockPaintedBricks(DyeColor.MAGENTA));

    public static final DeferredBlock<WallBlock> MAGENTA_PAINTED_WALL = registerBlock("magenta_painted_wall",
            () -> new ColoredWall(DyeColor.MAGENTA, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));

    public static final DeferredBlock<StairBlock> MAGENTA_PAINTED_STAIRS = registerBlock("magenta_painted_stairs",
            () -> new ColoredStairs(DyeColor.MAGENTA, ModBlocks.MAGENTA_PAINTED_BRICK.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> MAGENTA_PAINTED_SLAB = registerBlock("magenta_painted_slab",
            () -> new ColoredSlab(DyeColor.MAGENTA, BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops()));



    public static final DeferredBlock<Block> BYZANTINE_TILES = registerBlock("byzantine_tiles",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<Block> BYZANTINE_STONE_TILES = registerBlock("byzantine_stone_tiles",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<Block> BYZANTINE_SANDSTONE_TILES = registerBlock(
            "byzantine_sandstone_tiles",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<Block> BYZANTINE_STONE_TILES_ORNAMENT = registerBlock(
            "byzantine_stone_tiles_ornament",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<Block> BYZANTINE_SANDSTONE_TILES_ORNAMENT = registerBlock(
            "byzantine_sandstone_tiles_ornament",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS)));


    public static final DeferredBlock<StairBlock> BYZANTINE_TILES_STAIRS = registerBlock("byzantine_tiles_stairs",
            () -> new StairBlock(ModBlocks.BYZANTINE_TILES.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> BYZANTINE_TILES_SLAB = registerBlock("byzantine_tiles_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    // --- NATURAL MUDBRICK DRYING PROGRESSION ---
    public static final DeferredBlock<Block> MUDBRICK = registerBlock("mudbrick",
            () -> new MudBlock(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<Block> DRIED_MUDBRICK = registerBlock("dried_mudbrick",
            () -> new MudBlock(() -> ModBlocks.MUDBRICK.get(), BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<Block> DRYING_MUDBRICK = registerBlock("drying_mudbrick",
            () -> new MudBlock(() -> ModBlocks.DRIED_MUDBRICK.get(), BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<Block> WET_MUDBRICK = registerBlock("wet_mudbrick",
            () -> new MudBlock(() -> ModBlocks.DRYING_MUDBRICK.get(), BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS)));


    // --- WAXED MUDBRICK VARIANTS (IMMUNE TO RANDOM TICKS) ---
    public static final DeferredBlock<Block> WAXED_WET_MUDBRICK = registerBlock("waxed_wet_mudbrick",
            () -> new MudBlock(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<Block> WAXED_DRYING_MUDBRICK = registerBlock("waxed_drying_mudbrick",
            () -> new MudBlock(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<Block> WAXED_DRIED_MUDBRICK = registerBlock("waxed_dried_mudbrick",
            () -> new MudBlock(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<Block> WAXED_MUDBRICK = registerBlock("waxed_mudbrick",
            () -> new MudBlock(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<Block> SMOOTH_MUDBRICK = registerBlock("smooth_mudbrick",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<Block> DECORATED_MUDBRICK = registerBlock("decorated_mudbrick",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<Block> ORNAMENTED_MUDBRICK = registerBlock("ornamented_mudbrick",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<WallBlock> MUDBRICK_WALL = registerBlock("mudbrick_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<StairBlock> MUDBRICK_STAIRS = registerBlock("mudbrick_stairs",
            () -> new StairBlock(ModBlocks.MUDBRICK.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> MUDBRICK_SLAB = registerBlock("mudbrick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> CARVED_SANDSTONE = registerBlock("carved_sandstone",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final DeferredBlock<WallBlock> CARVED_SANDSTONE_WALL = registerBlock("carved_sandstone_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));

    public static final DeferredBlock<StairBlock> CARVED_SANDSTONE_STAIRS = registerBlock(
            "carved_sandstone_stairs",
            () -> new StairBlock(ModBlocks.CARVED_SANDSTONE.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()
                            .sound(SoundType.STONE)));

    public static final DeferredBlock<SlabBlock> CARVED_SANDSTONE_SLAB = registerBlock(
            "carved_sandstone_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));

    public static final DeferredBlock<Block> CARVED_RED_SANDSTONE = registerBlock("carved_red_sandstone",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final DeferredBlock<WallBlock> CARVED_RED_SANDSTONE_WALL = registerBlock(
            "carved_red_sandstone_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));

    public static final DeferredBlock<StairBlock> CARVED_RED_SANDSTONE_STAIRS = registerBlock(
            "carved_red_sandstone_stairs",
            () -> new StairBlock(ModBlocks.CARVED_RED_SANDSTONE.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final DeferredBlock<SlabBlock> CARVED_RED_SANDSTONE_SLAB = registerBlock(
            "carved_red_sandstone_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));

    public static final DeferredBlock<Block> CARVED_OCHRE_SANDSTONE = registerBlock("carved_ochre_sandstone",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final DeferredBlock<WallBlock> CARVED_OCHRE_SANDSTONE_WALL = registerBlock(
            "carved_ochre_sandstone_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));

    public static final DeferredBlock<StairBlock> CARVED_OCHRE_SANDSTONE_STAIRS = registerBlock(
            "carved_ochre_sandstone_stairs",
            () -> new StairBlock(ModBlocks.CARVED_OCHRE_SANDSTONE.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final DeferredBlock<SlabBlock> CARVED_OCHRE_SANDSTONE_SLAB = registerBlock(
            "carved_ochre_sandstone_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));

    public static final DeferredBlock<Block> ALCHEMIST_EXPLOSIVE = registerBlock("alchemist_explosive",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<Block> SOD_OAK_PLANKS = registerBlock("sod_oak_planks",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> SOD_BAMBOO_PLANKS = registerBlock("sod_bamboo_planks",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> SOD_MANGROVE_PLANKS = registerBlock("sod_mangrove_planks",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> SOD_CRIMSON_PLANKS = registerBlock("sod_crimson_planks",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> SOD_WARPED_PLANKS = registerBlock("sod_warped_planks",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> SOD_MALUS_PLANKS = registerBlock("sod_malus_planks",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> SOD_SPRUCE_PLANKS = registerBlock("sod_spruce_planks",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> SOD_BIRCH_PLANKS = registerBlock("sod_birch_planks",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> SOD_JUNGLE_PLANKS = registerBlock("sod_jungle_planks",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> SOD_ACACIA_PLANKS = registerBlock("sod_acacia_planks",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> SOD_DARK_OAK_PLANKS = registerBlock("sod_dark_oak_planks",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> ICE_BRICK = registerBlock("ice_brick",
            () -> new HalfTransparentBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.ICE).strength(2.8F).friction(0.989F)
                    .noOcclusion().sound(SoundType.GLASS)
                    .isSuffocating((s, g, p) -> false)
                    .isViewBlocking((s, g, p) -> false)));

    public static final DeferredBlock<Block> SNOW_BRICK = registerBlock("snow_brick",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.SNOW)));

    public static final DeferredBlock<WallBlock> SNOW_WALL = registerBlock("snow_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()
                    .sound(SoundType.SNOW)));

    public static final DeferredBlock<Block> SHOUT = registerBlock("shout",
            () -> new ShoutPanelBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()
                    .sound(SoundType.SNOW)));

    public static final DeferredBlock<Block> INUIT_CARVING = registerBlock("inuit_carving",
            () -> new InuitCarving(BlockBehaviour.Properties.of()
                    .strength(4f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.WOOD)
                    .noOcclusion() // Tells the engine not to hide adjacent faces
                    .noOcclusion() // (Ensure this is applied cleanly)
                    .isViewBlocking((state, level, pos) -> false) // Allows light to pass through the empty air space
                    .isSuffocating((state, level, pos) -> false)  // Prevents the block from suffocating mobs/causing black lighting artifacts
            ));

    public static final DeferredBlock<Block> INUIT_FIRE_PIT = registerBlock("inuit_fire_pit",
            () -> new FirePit(BlockBehaviour.Properties.of()
                    .strength(2.0f)
                    .sound(SoundType.WOOD)
                    .noOcclusion() // Disables aggressive optimization culling for transparent/complex models
                    .lightLevel(state -> state.getValue(FirePit.LIT) ? 15 : 0)
            ));

    public static final DeferredBlock<Block> GRAY_TILES = registerBlock("gray_tiles",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<StairBlock> GRAY_TILES_STAIRS = registerBlock("gray_tiles_stairs",
            () -> new StairBlock(ModBlocks.GRAY_TILES.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> GRAY_TILES_SLAB = registerBlock("gray_tiles_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<WallBlock> GRAY_TILES_WALL = registerBlock("gray_tiles_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> GREEN_TILES = registerBlock("green_tiles",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<StairBlock> GREEN_TILES_STAIRS = registerBlock("green_tiles_stairs",
            () -> new StairBlock(ModBlocks.GREEN_TILES.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> GREEN_TILES_SLAB = registerBlock("green_tiles_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<WallBlock> GREEN_TILES_WALL = registerBlock("green_tiles_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> BROWN_TILES = registerBlock("brown_tiles",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.MUD_BRICKS)));

    public static final DeferredBlock<StairBlock> BROWN_TILES_STAIRS = registerBlock("brown_tiles_stairs",
            () -> new StairBlock(ModBlocks.BROWN_TILES.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<SlabBlock> BROWN_TILES_SLAB = registerBlock("brown_tiles_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<WallBlock> BROWN_TILES_WALL = registerBlock("brown_tiles_wall",
            () -> new WallBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassBlock> WHITE_STAINED_GLASS_WINDOWS = registerBlock("white_stained_glass_windows",
            () -> new StainedGlassBlock(DyeColor.WHITE, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassPaneBlock> WHITE_STAINED_GLASS_PANE_WINDOWS = registerBlock("white_stained_glass_pane_windows",
            () -> new StainedGlassPaneBlock(DyeColor.WHITE, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassBlock> BLUE_STAINED_GLASS_WINDOWS = registerBlock("blue_stained_glass_windows",
            () -> new StainedGlassBlock(DyeColor.BLUE, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassPaneBlock> BLUE_STAINED_GLASS_PANE_WINDOWS = registerBlock("blue_stained_glass_pane_windows",
            () -> new StainedGlassPaneBlock(DyeColor.BLUE, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassBlock> RED_STAINED_GLASS_WINDOWS = registerBlock("red_stained_glass_windows",
            () -> new StainedGlassBlock(DyeColor.RED, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassPaneBlock> RED_STAINED_GLASS_PANE_WINDOWS = registerBlock("red_stained_glass_pane_windows",
            () -> new StainedGlassPaneBlock(DyeColor.RED, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassBlock> BLACK_STAINED_GLASS_WINDOWS = registerBlock("black_stained_glass_windows",
            () -> new StainedGlassBlock(DyeColor.BLACK, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassPaneBlock> BLACK_STAINED_GLASS_PANE_WINDOWS = registerBlock("black_stained_glass_pane_windows",
            () -> new StainedGlassPaneBlock(DyeColor.BLACK, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassBlock> BROWN_STAINED_GLASS_WINDOWS = registerBlock("brown_stained_glass_windows",
            () -> new StainedGlassBlock(DyeColor.BROWN, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassPaneBlock> BROWN_STAINED_GLASS_PANE_WINDOWS = registerBlock("brown_stained_glass_pane_windows",
            () -> new StainedGlassPaneBlock(DyeColor.BROWN, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassBlock> CYAN_STAINED_GLASS_WINDOWS = registerBlock("cyan_stained_glass_windows",
            () -> new StainedGlassBlock(DyeColor.CYAN, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassPaneBlock> CYAN_STAINED_GLASS_PANE_WINDOWS = registerBlock("cyan_stained_glass_pane_windows",
            () -> new StainedGlassPaneBlock(DyeColor.CYAN, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassBlock> GRAY_STAINED_GLASS_WINDOWS = registerBlock("gray_stained_glass_windows",
            () -> new StainedGlassBlock(DyeColor.GRAY, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassPaneBlock> GRAY_STAINED_GLASS_PANE_WINDOWS = registerBlock("gray_stained_glass_pane_windows",
            () -> new StainedGlassPaneBlock(DyeColor.GRAY, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassBlock> GREEN_STAINED_GLASS_WINDOWS = registerBlock("green_stained_glass_windows",
            () -> new StainedGlassBlock(DyeColor.GREEN, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassPaneBlock> GREEN_STAINED_GLASS_PANE_WINDOWS = registerBlock("green_stained_glass_pane_windows",
            () -> new StainedGlassPaneBlock(DyeColor.GREEN, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassBlock> LIGHT_BLUE_STAINED_GLASS_WINDOWS = registerBlock("light_blue_stained_glass_windows",
            () -> new StainedGlassBlock(DyeColor.LIGHT_BLUE, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassPaneBlock> LIGHT_BLUE_STAINED_GLASS_PANE_WINDOWS = registerBlock("light_blue_stained_glass_pane_windows",
            () -> new StainedGlassPaneBlock(DyeColor.LIGHT_BLUE, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassBlock> LIGHT_GRAY_STAINED_GLASS_WINDOWS = registerBlock("light_gray_stained_glass_windows",
            () -> new StainedGlassBlock(DyeColor.LIGHT_GRAY, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassPaneBlock> LIGHT_GRAY_STAINED_GLASS_PANE_WINDOWS = registerBlock("light_gray_stained_glass_pane_windows",
            () -> new StainedGlassPaneBlock(DyeColor.LIGHT_GRAY, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassBlock> LIME_STAINED_GLASS_WINDOWS = registerBlock("lime_stained_glass_windows",
            () -> new StainedGlassBlock(DyeColor.LIME, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassPaneBlock> LIME_STAINED_GLASS_PANE_WINDOWS = registerBlock("lime_stained_glass_pane_windows",
            () -> new StainedGlassPaneBlock(DyeColor.LIME, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassBlock> MAGENTA_STAINED_GLASS_WINDOWS = registerBlock("magenta_stained_glass_windows",
            () -> new StainedGlassBlock(DyeColor.MAGENTA, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassPaneBlock> MAGENTA_STAINED_GLASS_PANE_WINDOWS = registerBlock("magenta_stained_glass_pane_windows",
            () -> new StainedGlassPaneBlock(DyeColor.MAGENTA, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassBlock> ORANGE_STAINED_GLASS_WINDOWS = registerBlock("orange_stained_glass_windows",
            () -> new StainedGlassBlock(DyeColor.ORANGE, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassPaneBlock> ORANGE_STAINED_GLASS_PANE_WINDOWS = registerBlock("orange_stained_glass_pane_windows",
            () -> new StainedGlassPaneBlock(DyeColor.ORANGE, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassBlock> PINK_STAINED_GLASS_WINDOWS = registerBlock("pink_stained_glass_windows",
            () -> new StainedGlassBlock(DyeColor.PINK, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassPaneBlock> PINK_STAINED_GLASS_PANE_WINDOWS = registerBlock("pink_stained_glass_pane_windows",
            () -> new StainedGlassPaneBlock(DyeColor.PINK, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassBlock> PURPLE_STAINED_GLASS_WINDOWS = registerBlock("purple_stained_glass_windows",
            () -> new StainedGlassBlock(DyeColor.PURPLE, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassPaneBlock> PURPLE_STAINED_GLASS_PANE_WINDOWS = registerBlock("purple_stained_glass_pane_windows",
            () -> new StainedGlassPaneBlock(DyeColor.PURPLE, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassBlock> YELLOW_STAINED_GLASS_WINDOWS = registerBlock("yellow_stained_glass_windows",
            () -> new StainedGlassBlock(DyeColor.YELLOW, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassPaneBlock> YELLOW_STAINED_GLASS_PANE_WINDOWS = registerBlock("yellow_stained_glass_pane_windows",
            () -> new StainedGlassPaneBlock(DyeColor.YELLOW, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassBlock> YELLOW_RED_STAINED_GLASS_WINDOWS = registerBlock("yellow_red_stained_glass_windows",
            () -> new StainedGlassBlock(DyeColor.ORANGE, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassPaneBlock> YELLOW_RED_STAINED_GLASS_PANE_WINDOWS = registerBlock("yellow_red_stained_glass_pane_windows",
            () -> new StainedGlassPaneBlock(DyeColor.ORANGE, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));


    public static final DeferredBlock<StainedGlassBlock> RED_BLUE_SQUARE_STAINED_GLASS_WINDOWS = registerBlock("red_blue_square_stained_glass_windows",
            () -> new StainedGlassBlock(DyeColor.PURPLE, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassPaneBlock> RED_BLUE_SQUARE_STAINED_GLASS_PANE_WINDOWS = registerBlock("red_blue_square_stained_glass_pane_windows",
            () -> new StainedGlassPaneBlock(DyeColor.PURPLE, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));


    public static final DeferredBlock<StainedGlassBlock> GREEN_BLUE_SQUARE_STAINED_GLASS_WINDOWS = registerBlock("green_blue_square_stained_glass_windows",
            () -> new StainedGlassBlock(DyeColor.GREEN, BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassPaneBlock> GREEN_BLUE_SQUARE_STAINED_GLASS_PANE_WINDOWS = registerBlock("green_blue_square_stained_glass_pane_windows",
            () -> new StainedGlassPaneBlock(DyeColor.GREEN, BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));


    public static final DeferredBlock<StainedGlassBlock> ROSETTA_STAINED_GLASS_WINDOWS = registerBlock("rosetta_stained_glass_windows",
            () -> new StainedGlassBlock(DyeColor.PINK, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassPaneBlock> ROSETTA_STAINED_GLASS_PANE_WINDOWS = registerBlock("rosetta_stained_glass_pane_windows",
            () -> new PaintedStainedGlassPaneBlock(DyeColor.PINK, BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassBlock> ROSETTA_STAINED_GLASS_WINDOWS_CENTER = registerBlock("rosetta_stained_glass_windows_center",
            () -> new StainedGlassBlock(DyeColor.PINK, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassBlock> ROSETTA_STAINED_GLASS_WINDOWS_LEFT_BOTTOM_CORNER = registerBlock("rosetta_stained_glass_windows_left_bottom_corner",
            () -> new StainedGlassBlock(DyeColor.PINK, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));
    public static final DeferredBlock<StainedGlassBlock> ROSETTA_STAINED_GLASS_WINDOWS_LEFT_TOP_CORNER = registerBlock("rosetta_stained_glass_windows_left_top_corner",
            () -> new StainedGlassBlock(DyeColor.PINK, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));
    public static final DeferredBlock<StainedGlassBlock> ROSETTA_STAINED_GLASS_WINDOWS_RIGHT_TOP_CORNER = registerBlock("rosetta_stained_glass_windows_right_top_corner",
            () -> new StainedGlassBlock(DyeColor.PINK, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));
    public static final DeferredBlock<StainedGlassBlock> ROSETTA_STAINED_GLASS_WINDOWS_RIGHT_BOTTOM_CORNER = registerBlock("rosetta_stained_glass_windows_right_bottom_corner",
            () -> new StainedGlassBlock(DyeColor.PINK, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassBlock> ROSETTA_STAINED_GLASS_WINDOWS_BOTTOM = registerBlock("rosetta_stained_glass_windows_bottom",
            () -> new StainedGlassBlock(DyeColor.PINK, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));
    public static final DeferredBlock<StainedGlassBlock> ROSETTA_STAINED_GLASS_WINDOWS_LEFT= registerBlock("rosetta_stained_glass_windows_left",
            () -> new StainedGlassBlock(DyeColor.PINK, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));
    public static final DeferredBlock<StainedGlassBlock> ROSETTA_STAINED_GLASS_WINDOWS_TOP = registerBlock("rosetta_stained_glass_windows_top",
            () -> new StainedGlassBlock(DyeColor.PINK, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));
    public static final DeferredBlock<StainedGlassBlock> ROSETTA_STAINED_GLASS_WINDOWS_RIGHT = registerBlock("rosetta_stained_glass_windows_right",
            () -> new StainedGlassBlock(DyeColor.PINK, BlockBehaviour.Properties.of().strength(2f).noOcclusion().requiresCorrectToolForDrops()));

    public static final DeferredBlock<StainedGlassPaneBlock> PAPER_WALL = registerBlock("paper_wall",
            () -> new StainedGlassPaneBlock(null,BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<IronBarsBlock> WOODEN_BARS = registerBlock("wooden_bars",
            () -> new IronBarsBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<IronBarsBlock> DARK_WOODEN_BARS = registerBlock("dark_wooden_bars",
            () -> new IronBarsBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));


    public static final DeferredBlock<IronBarsBlock> CARVED_INDIAN_FRAME = registerBlock("carved_indian_frame",
            () -> new IronBarsBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));


    public static final DeferredBlock<IronBarsBlock> CARVED_INDIAN_WINDOW = registerBlock("carved_indian_window",
            () -> new IronBarsBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));




    public static final VoxelShape[] MILL_RICE_SHAPES = new VoxelShape[]{ Block.box(0.0, 0.0, 0.0, 16.0, 6.0, 16.0),
            Block.box(0.0, 0.0, 0.0, 16.0, 14.0, 16.0)};
    public static final DeferredBlock<Block> MILLENAIRE_RICE_CROP = BLOCKS.register("millenaire_rice_crop",
            () -> new ModCropBlock(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.BEETROOTS), 1,
                    () -> ModItems.MILLENAIRE_RICE, MILL_RICE_SHAPES));

    public static final VoxelShape[] MILL_TURMERAL_SHAPES = new VoxelShape[]{ Block.box(0.0, 0.0, 0.0, 16.0, 4.0, 16.0),
            Block.box(0.0, 0.0, 0.0, 16.0, 14.0, 16.0)};
    public static final DeferredBlock<Block> TURMERIC_CROP = BLOCKS.register("turmeric_crop",
            () -> new ModCropBlock(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.BEETROOTS), 1,
                    () -> ModItems.TURMERIC, MILL_TURMERAL_SHAPES));

    public static final VoxelShape[] MILL_MAIZE_SHAPES = new VoxelShape[]{ Block.box(0.0, 0.0, 0.0, 16.0, 9.0, 16.0),
            Block.box(0.0, 0.0, 0.0, 16.0, 15.0, 16.0)};
    public static final DeferredBlock<Block> MAIZE_CROP = BLOCKS.register("maize_crop",
            () -> new ModCropBlock(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.BEETROOTS), 1,
                    () -> ModItems.MAIZE, MILL_MAIZE_SHAPES));

public static final VoxelShape[] MILL_WINE_CROP = new VoxelShape[]{ Block.box(0.0, 0.0, 0.0, 16.0, 16.0, 16.0),
        Block.box(0.0, 0.0, 0.0, 16.0, 16.0, 16.0)};
    public static final VoxelShape[] MILL_WINE_CROP_TOP = new VoxelShape[]{ Block.box(0.0, 0.0, 0.0, 16.0, 15.0, 16.0),
            Block.box(0.0, 0.0, 0.0, 16.0, 15.0, 16.0)};
    public static final DeferredBlock<Block> WINE_CROP = BLOCKS.register("wine_crop",
            () -> new ModBushTwoBlock(BlockBehaviour.Properties.of()
                    .noCollission().strength(0.3f).noOcclusion()
                    .sound(SoundType.SWEET_BERRY_BUSH).mapColor(MapColor.PLANT).randomTicks()
                    , 1, MILL_WINE_CROP_TOP, MILL_WINE_CROP,
                    () -> ModItems.GRAPES, new Block[] { Blocks.FARMLAND, Blocks.GRASS_BLOCK}
            ));




    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
