package net.hioenurs.simplemod.datagen;

import net.hioenurs.simplemod.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.Compostable;
import net.neoforged.neoforge.registries.datamaps.builtin.FurnaceFuel;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

import java.util.concurrent.CompletableFuture;

public class ModDataMapProvider extends DataMapProvider {
    protected ModDataMapProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void gather() {
        this.builder(NeoForgeDataMaps.FURNACE_FUELS)
                .add(ModItems.AZERITE_SHARD.getId(), new FurnaceFuel(8000), false)
                .add(ModItems.RAW_AZERITE.getId(), new FurnaceFuel(4000), false);

        this.builder(NeoForgeDataMaps.COMPOSTABLES)
                .add(ModItems.MILLENAIRE_RICE.getId(), new Compostable(0.1f), false)
                .add(ModItems.TURMERIC.getId(), new Compostable(0.05f), false)
                .add(ModItems.GRAPES.getId(), new Compostable(0.2f), false)
                .add(ModItems.MAIZE.getId(), new Compostable(0.15f), false);

    }
}
