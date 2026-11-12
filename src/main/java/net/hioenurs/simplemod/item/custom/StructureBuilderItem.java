package net.hioenurs.simplemod.item.custom;

import net.hioenurs.simplemod.util.BuildManager;
import net.minecraft.core.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.StructureAccess;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.pieces.PiecesContainer;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

import java.util.Optional;

public class StructureBuilderItem extends Item {
    public StructureBuilderItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        if (level instanceof ServerLevel serverLevel) {
            BlockPos origin = context.getClickedPos().above();
            Direction playerDirection = context.getHorizontalDirection();

            Rotation rotation = switch (playerDirection) {
                case EAST -> Rotation.NONE;
                case SOUTH -> Rotation.CLOCKWISE_90;
                case WEST -> Rotation.CLOCKWISE_180;
                default -> Rotation.COUNTERCLOCKWISE_90; // NORTH
            };

            StructureTemplateManager manager = serverLevel.getStructureManager();
            ResourceLocation location = ResourceLocation.fromNamespaceAndPath("simplemod", "abbay_a10");
            Optional<StructureTemplate> templateOpt = manager.get(location);

            if (templateOpt.isPresent()) {
                StructureTemplate template = templateOpt.get();

                Vec3i rawSize = template.getSize();
                int width = rawSize.getX();
                int height = rawSize.getY();
                int depth = rawSize.getZ();

                int finalX = (rotation == Rotation.CLOCKWISE_90 || rotation == Rotation.COUNTERCLOCKWISE_90) ? depth : width;
                int finalZ = (rotation == Rotation.CLOCKWISE_90 || rotation == Rotation.COUNTERCLOCKWISE_90) ? width : depth;

                BlockPos oppositeCorner = origin.offset(finalX - 1, height - 1, finalZ - 1);
                BoundingBox structureBounds = BoundingBox.fromCorners(origin, oppositeCorner);

                try {
                    var structureRegistry = serverLevel.registryAccess().registryOrThrow(Registries.STRUCTURE);
                    Optional<Holder.Reference<Structure>> structureHolder = structureRegistry.getHolder(
                            ResourceLocation.withDefaultNamespace("village_plains")
                    );

                    if (structureHolder.isPresent()) {
                        Structure structureKey = structureHolder.get().value();
                        ChunkPos chunkPos = new ChunkPos(origin);

                        // Define a custom, completely empty footprint piece inline
                        StructurePiece footprintPiece = new StructurePiece(StructurePieceType.MINE_SHAFT_ROOM, 0, structureBounds) {
                            @Override
                            protected void addAdditionalSaveData(StructurePieceSerializationContext context, CompoundTag tag) {}

                            @Override
                            public void postProcess(WorldGenLevel genLevel, StructureManager structManager, ChunkGenerator generator,
                                                    RandomSource random, BoundingBox box, ChunkPos chunk, BlockPos pos) {
                                // Do nothing: We let BuildManager generate the actual blocks!
                            }
                        };

                        // Wrap it up for our StructureStart layout
                        PiecesContainer piecesContainer = new PiecesContainer(java.util.List.of(footprintPiece));

                        StructureStart dynamicStart = new StructureStart(
                                structureKey,
                                chunkPos,
                                1,
                                piecesContainer
                        );

                        StructureAccess structureAccess = serverLevel.getChunk(chunkPos.x, chunkPos.z);
                        structureAccess.setStartForStructure(structureKey, dynamicStart);

                        serverLevel.structureManager().setStartForStructure(
                                SectionPos.of(origin),
                                structureKey,
                                dynamicStart,
                                structureAccess
                        );
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                // We pass the origin and the rotation to our manager
                BuildManager.startBuild(serverLevel, templateOpt.get(), origin, rotation);
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}