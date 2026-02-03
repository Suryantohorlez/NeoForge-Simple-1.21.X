package net.hioenurs.simplemod.util;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtIo;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import java.io.InputStream;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class NbtStructureReader {
    public static class BlockEntry {
        public final BlockPos pos;
        public final BlockState state;

        public BlockEntry(BlockPos pos, BlockState state) {
            this.pos = pos;
            this.state = state;
        }
    }

    public static List<BlockEntry> readStructure(ResourceLocation resource) {
        List<BlockEntry> entries = new ArrayList<>();
        try (InputStream stream = NbtStructureReader.class.getClassLoader()
                .getResourceAsStream("data/" + resource.getNamespace() + "/structures/" + resource.getPath() + ".nbt")) {

            if (stream == null) {
                System.out.println("[NBTReader] File not found: " + resource);
                return entries;
            }

            CompoundTag rootTag = NbtIo.read((Path) stream);

            ListTag blocks = rootTag.getList("blocks", 10); // 10 = CompoundTag
            for (int i = 0; i < blocks.size(); i++) {
                CompoundTag blockTag = blocks.getCompound(i);

                CompoundTag posTag = blockTag.getCompound("pos");
                int x = posTag.getInt("x");
                int y = posTag.getInt("y");
                int z = posTag.getInt("z");

                String name = blockTag.getString("name");
                Block block = BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("minecraft",name));
                BlockState state = (block != null) ? block.defaultBlockState() : Blocks.STONE.defaultBlockState();

                entries.add(new BlockEntry(new BlockPos(x, y, z), state));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return entries;
    }
}