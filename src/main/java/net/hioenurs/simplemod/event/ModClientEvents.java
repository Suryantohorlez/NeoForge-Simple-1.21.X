package net.hioenurs.simplemod.event;

import net.hioenurs.simplemod.SimpleMod;
import net.hioenurs.simplemod.item.ModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ComputeFovModifierEvent;

@EventBusSubscriber(modid = SimpleMod.MODID, value =  Dist.CLIENT)
public class ModClientEvents {
    @SubscribeEvent
    public static void onComputeFovModifierEvent(ComputeFovModifierEvent event) {
        if (event.getPlayer().isUsingItem()) {
            ItemStack useStack = event.getPlayer().getUseItem();
            Item item = useStack.getItem();

            // Group the bow checks inside parentheses safely
            if (item == ModItems.SELJUK_BOW.get() ||
                    item == ModItems.INUIT_BOW.get() ||
                    item == ModItems.YUMI_BOW.get()) {

                int ticksUsingItem = event.getPlayer().getTicksUsingItem();
                float deltaTicks = (float) ticksUsingItem / 20f;

                if (deltaTicks > 1f) {
                    deltaTicks = 1f;
                } else {
                    deltaTicks *= deltaTicks;
                }

                float fovModifier = 1f - (deltaTicks * 0.15f);
                event.setNewFovModifier(fovModifier);
            }
        }
    }
}
