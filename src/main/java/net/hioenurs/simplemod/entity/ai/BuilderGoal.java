package net.hioenurs.simplemod.entity.ai;

import net.hioenurs.simplemod.entity.custom.BuilderEntity;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

import java.util.EnumSet;

public class BuilderGoal extends Goal {
    private final BuilderEntity builder;
    public final ResourceKey<Structure> structureKey;

    public BuilderGoal(BuilderEntity builder, ResourceKey<Structure> structureKey) {
        this.builder = builder;
        this.structureKey = structureKey;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }
    @Override
    public boolean canUse() {
        return !builder.isAsleep() && builder.hasNextBuildTarget();
    }

    @Override
    public void tick() {
        if (!builder.hasNextBuildTarget()) return;

        StructureTemplate.StructureBlockInfo next = builder.pollNextTarget();
        if (next == null) return;

        // Move to the block
        if (!builder.blockPosition().closerThan(next.pos(), 2.0)) {
            builder.getNavigation().moveTo(next.pos().getX(), next.pos().getY(), next.pos().getZ(), 1.0);
            return;
        }

        // Place the block
        builder.level().setBlock(next.pos(), next.state(), 3);
        builder.swing(InteractionHand.MAIN_HAND);

    }
}
