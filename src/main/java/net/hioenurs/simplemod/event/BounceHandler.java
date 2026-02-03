package net.hioenurs.simplemod.event;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import java.util.List;

public class BounceHandler {
    public static void init() {
        NeoForge.EVENT_BUS.addListener(BounceHandler::onPlayerTick);
    }

    private static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();

        if (player.isSpectator()) return; // skip spectators if you want
        if (player.onGround()) return;  // only while airborne

        Level level = player.level();

        // Only check when falling
        if (player.getDeltaMovement().y < -0.3) {
            // Check for slime directly beneath the player
            AABB checkBox = player.getBoundingBox().move(0, -0.1, 0).inflate(0.5, 0, 0.5);
            List<Slime> slimes = level.getEntitiesOfClass(Slime.class, checkBox);

            if (!slimes.isEmpty()) {
                // Calculate bounce strength from fall speed
                double fallVelocity = -player.getDeltaMovement().y;
                double bounce = Math.min(1.0D + fallVelocity * 0.5D, 2.5D);

                // Apply bounce
                player.setDeltaMovement(
                        player.getDeltaMovement().x,
                        bounce,
                        player.getDeltaMovement().z
                );
                player.hurtMarked = true;


                // Pick the first slime under the player
                Slime slime = slimes.get(0);

                // Damage the slime (not the player)
                slime.hurt(level.damageSources().playerAttack(player), 4.0F); // 4 damage (2 hearts)


                // Effects
                slime.playSound(SoundEvents.SLIME_JUMP, 1.0F, 1.0F);
                level.addParticle(ParticleTypes.ITEM_SLIME,
                        slime.getX(),
                        slime.getY() + slime.getBbHeight(),
                        slime.getZ(),
                        0.0, 0.1, 0.0);
            }
        }
    }
}
