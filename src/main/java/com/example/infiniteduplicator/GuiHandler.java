package com.example.infiniteduplicator;

import com.example.infiniteduplicator.container.ContainerDuplicator;
import com.example.infiniteduplicator.tile.TileEntityDuplicator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler {
    @Override public Object getServerGuiElement(int id, EntityPlayer player, World world, int x, int y, int z) {
        if (id != 0) return null;
        if (!(world.getTileEntity(new net.minecraft.util.math.BlockPos(x, y, z)) instanceof TileEntityDuplicator)) return null;
        return new ContainerDuplicator(player.inventory, (TileEntityDuplicator) world.getTileEntity(new net.minecraft.util.math.BlockPos(x, y, z)));
    }
    @Override public Object getClientGuiElement(int id, EntityPlayer player, World world, int x, int y, int z) {
        if (id != 0) return null;
        if (!(world.getTileEntity(new net.minecraft.util.math.BlockPos(x, y, z)) instanceof TileEntityDuplicator)) return null;
        return new com.example.infiniteduplicator.client.GuiDuplicator(player.inventory, (TileEntityDuplicator) world.getTileEntity(new net.minecraft.util.math.BlockPos(x, y, z)));
    }
}
