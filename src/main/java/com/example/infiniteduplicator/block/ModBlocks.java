package com.example.infiniteduplicator.block;

import com.example.infiniteduplicator.InfiniteItemDuplicator;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class ModBlocks {
    public static final BlockDuplicator DUPLICATOR = new BlockDuplicator();
    private ModBlocks() { }

    public static class BlockDuplicator extends Block {
        public BlockDuplicator() {
            super(Material.ROCK);
            setRegistryName(InfiniteItemDuplicator.MODID, "duplicator");
            setUnlocalizedName(InfiniteItemDuplicator.MODID + ".duplicator");
            setHardness(2.0F);
            setResistance(6.0F);
            setCreativeTab(InfiniteItemDuplicator.TAB);
        }

        @Override public boolean hasTileEntity(IBlockState state) { return true; }
        @Override public TileEntity createTileEntity(World world, IBlockState state) {
            return new com.example.infiniteduplicator.tile.TileEntityDuplicator();
        }

        @Override
        public boolean onBlockActivated(World world, BlockPos pos, IBlockState state,
                EntityPlayer player, EnumHand hand, EnumFacing facing,
                float hitX, float hitY, float hitZ) {
            if (!world.isRemote) player.openGui(InfiniteItemDuplicator.INSTANCE, 0, world, pos.getX(), pos.getY(), pos.getZ());
            return true;
        }
    }
}
