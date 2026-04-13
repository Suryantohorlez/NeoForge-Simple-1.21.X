package net.hioenurs.simplemod.entity.custom;

import net.hioenurs.simplemod.entity.ai.BuilderGoal;
import net.hioenurs.simplemod.util.NbtStructureReader;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

import java.util.*;

public class BuilderEntity extends PathfinderMob {
    private BlockPos origin;
    private Queue<StructureTemplate.StructureBlockInfo> buildQueue = new LinkedList<>();
    private Queue<StructureTemplate.StructureBlockInfo> repairQueue = new LinkedList<>();
    private Map<BlockPos, BlockState> structureMap = new HashMap<>();

    private boolean asleep = false;
    private int buildCooldown = 0;


    public BuilderEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
       // this.goalSelector.addGoal(0, new FloatGoal(this));
       // this.goalSelector.addGoal(2, new SleepGoal(this));
        ResourceLocation id;
        id = ResourceLocation.fromNamespaceAndPath("minecraft","desert_pyramid");
        ResourceKey resourceKey = ResourceKey.create(Registries.STRUCTURE, id);
        this.goalSelector.addGoal(1, new BuilderGoal(this,resourceKey));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0D)      // 10 hearts
                .add(Attributes.MOVEMENT_SPEED, 0.25D)  // walking speed
                .add(Attributes.ATTACK_DAMAGE, 2.0D);   // optional
    }

    @Override
    public void onAddedToLevel() {
        super.onAddedToLevel();
        if(!level().isClientSide) {
            origin = this.blockPosition().above();
            prepareBuild((ServerLevel) level(), origin);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) {return;}
        ServerLevel serverLevel = (ServerLevel) level();

        // cooldown between block placements
        if (buildCooldown > 0) {
            buildCooldown--;
            return;
        }

        // build  queue first
        StructureTemplate.StructureBlockInfo nextBlock = pollNextTarget();
        if(nextBlock != null) {
            // Move to the block
            if(!this.blockPosition().closerThan(nextBlock.pos(), 2.0D)) {
                this.getNavigation().moveTo(nextBlock.pos().getX(), nextBlock.pos().getY(), nextBlock.pos().getZ(), 1.0D);
                return;
            }
            // Place the block
            serverLevel.setBlock(nextBlock.pos(), nextBlock.state(), 3);
            this.swing(InteractionHand.MAIN_HAND); // optional animation
            buildCooldown = 10;
        }
        // During Day: check for repairs
        if (!asleep && buildQueue.isEmpty() && this.tickCount % 200 == 0) {
            checkForRepairs(serverLevel);
        }
    }


    /** --- Inventory check (optional) --- */
    public boolean takeFromInventory(Item item) {
        // TODO: implement real inventory
        return true; // always succeeds for now
    }

    public boolean isAsleep() {
        return asleep;
    }

    public boolean hasNextBuildTarget(){
        return !asleep && (!buildQueue.isEmpty() || !repairQueue.isEmpty());
    }

    public StructureTemplate.StructureBlockInfo pollNextTarget(){
        if (!buildQueue.isEmpty()){ return buildQueue.poll();}
        if (!repairQueue.isEmpty()){ return repairQueue.poll();}
        return null;
    }

    private void prepareBuild(ServerLevel serverLevel, BlockPos pos) {
        ResourceLocation houseId = ResourceLocation.fromNamespaceAndPath("minecraft", "swamp_hut");
        List<NbtStructureReader.BlockEntry> blocks = NbtStructureReader.readStructure(houseId);

        for (NbtStructureReader.BlockEntry entry : blocks) {
            BlockPos worldPos = origin.offset(entry.pos.getX(), entry.pos.getY(), entry.pos.getZ());
            buildQueue.add(new StructureTemplate.StructureBlockInfo(worldPos, entry.state, null));
            structureMap.put(worldPos, entry.state);
        }
    }

    // Utility to apply settings transformations: rotation / mirror etc.
// You'll need to implement this based on the settings you use.
    private BlockPos applySettingsToRelativePos(StructurePlaceSettings settings, BlockPos rel) {
        // NOTE: StructurePlaceSettings in vanilla handles rotation, mirror, etc. But there's no public method
        // that directly gives you a “transformed pos” given a rel pos (except via internal code).
        // You may need to replicate the logic (rotation, mirror offsets) depending on settings.
        // For now, just return rel (no transform).
        return rel;
    }

    // Scan for repairs
    private void checkForRepairs(ServerLevel serverLevel) {
        for (Map.Entry<BlockPos, BlockState> entry : structureMap.entrySet()) {
            BlockPos pos = entry.getKey();
            BlockState expected = entry.getValue();
            if(!serverLevel.getBlockState(pos).is(expected.getBlock())) {
                repairQueue.add(new StructureTemplate.StructureBlockInfo(pos, expected, null));
            }
        }
    }

    public void setAsleep(boolean asleep) {
        this.asleep = asleep;
    }

    public void announceNextBlock() {
        StructureTemplate.StructureBlockInfo nextBlock = pollNextTarget();
        if (nextBlock != null) {
            BlockPos pos = nextBlock.pos();
            String blockName = nextBlock.state().getBlock().getName().getString();
            String message = "Next block: " + blockName + " at " + pos.getX() + ", " + pos.getY() + ", " + pos.getZ();
            if (!level().isClientSide) {
                level().players().forEach(player ->
                        player.sendSystemMessage(Component.literal(message))
                );
            }
        } else {
            if (!level().isClientSide) {
                level().players().forEach(player ->
                        player.sendSystemMessage(Component.literal("No block to build!"))
                );
            }
        }
    }
    public void startBuilding() {
        if (buildQueue.isEmpty()) prepareBuild((ServerLevel) level(), this.blockPosition().above());
    }
}
