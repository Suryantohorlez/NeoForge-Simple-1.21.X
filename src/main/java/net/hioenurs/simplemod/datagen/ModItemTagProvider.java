package net.hioenurs.simplemod.datagen;

import net.hioenurs.simplemod.SimpleMod;
import net.hioenurs.simplemod.block.ModBlocks;
import net.hioenurs.simplemod.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {
    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                              CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, SimpleMod.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ItemTags.LOGS_THAT_BURN)
                .add(ModBlocks.MALUS_LOG.get().asItem())
                .add(ModBlocks.MALUS_WOOD.get().asItem())
                .add(ModBlocks.MALUS_STRIPPED_WOOD.get().asItem())
                .add(ModBlocks.MALUS_STRIPPED_LOG.get().asItem());
        tag(ItemTags.AXES)
                .add(ModItems.NORMAN_AXE.get())
                .add(ModItems.MAYAN_AXE.get())
                .add(ModItems.BYZANTINE_AXE.get());
        tag(ItemTags.HOES)
                .add(ModItems.NORMAN_HOE.get())
                .add(ModItems.MAYAN_HOE.get())
                .add(ModItems.BYZANTINE_HOE.get());
        tag(ItemTags.PICKAXES)
                .add(ModItems.NORMAN_PICKAXE.get())
                .add(ModItems.MAYAN_PICKAXE.get())
                .add(ModItems.BYZANTINE_PICKAXE.get());
        tag(ItemTags.SHOVELS)
                .add(ModItems.NORMAN_SHOVEL.get())
                .add(ModItems.MAYAN_SHOVEL.get())
                .add(ModItems.BYZANTINE_SHOVEL.get());
        tag(ItemTags.SWORDS)
                .add(ModItems.NORMAN_SWORD.get())
                .add(ModItems.MAYAN_MACE.get())
                .add(ModItems.BYZANTINE_MACE.get())
                .add(ModItems.TACHI_SWORD.get())
                .add(ModItems.SELJUK_SCIMITAR.get());

        tag(ItemTags.TRIMMABLE_ARMOR)
                .add(ModItems.NORMAN_HELMET.get())
                .add(ModItems.NORMAN_CHESTPLATE.get())
                .add(ModItems.NORMAN_LEGGINGS.get())
                .add(ModItems.NORMAN_BOOTS.get())
                .add(ModItems.BYZANTINE_HELMET.get())
                .add(ModItems.BYZANTINE_CHESTPLATE.get())
                .add(ModItems.BYZANTINE_LEGGINGS.get())
                .add(ModItems.BYZANTINE_BOOTS.get())
                .add(ModItems.INUIT_FUR_HELMET.get())
                .add(ModItems.INUIT_FUR_CHESTPLATE.get())
                .add(ModItems.INUIT_FUR_LEGGINGS.get())
                .add(ModItems.INUIT_FUR_BOOTS.get())
                .add(ModItems.JAPANESE_BLUE_HELMET.get())
                .add(ModItems.JAPANESE_BLUE_CHESTPLATE.get())
                .add(ModItems.JAPANESE_BLUE_LEGGINGS.get())
                .add(ModItems.JAPANESE_BLUE_BOOTS.get())
                .add(ModItems.JAPANESE_GUARD_HELMET.get())
                .add(ModItems.JAPANESE_GUARD_CHESTPLATE.get())
                .add(ModItems.JAPANESE_GUARD_LEGGINGS.get())
                .add(ModItems.JAPANESE_GUARD_BOOTS.get())
                .add(ModItems.JAPANESE_RED_HELMET.get())
                .add(ModItems.JAPANESE_RED_CHESTPLATE.get())
                .add(ModItems.JAPANESE_RED_LEGGINGS.get())
                .add(ModItems.JAPANESE_RED_BOOTS.get())
                .add(ModItems.MAYAN_QUEST_CROWN.get())
                .add(ModItems.SELJUK_TURBAN.get())
                .add(ModItems.SELJUK_HELMET.get())
                .add(ModItems.SELJUK_CHESTPLATE.get())
                .add(ModItems.SELJUK_LEGGINGS.get())
                .add(ModItems.SELJUK_BOOTS.get());

    }
}
