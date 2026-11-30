package com.example.infiniteduplicator;

import com.example.infiniteduplicator.block.ModBlocks;
import com.example.infiniteduplicator.proxy.CommonProxy;
import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.registries.IForgeRegistry;

@Mod(modid = InfiniteItemDuplicator.MODID, name = InfiniteItemDuplicator.NAME, version = InfiniteItemDuplicator.VERSION, acceptedMinecraftVersions = "[1.12.2]")
@EventBusSubscriber
public class InfiniteItemDuplicator {
    public static final String MODID = "infiniteduplicator";
    public static final String NAME = "Infinite Item Duplicator";
    public static final String VERSION = "1.0.0";

    @Mod.Instance(MODID)
    public static InfiniteItemDuplicator INSTANCE;

    @SidedProxy(clientSide = "com.example.infiniteduplicator.proxy.ClientProxy", serverSide = "com.example.infiniteduplicator.proxy.CommonProxy")
    public static CommonProxy PROXY;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        GameRegistry.registerTileEntity(com.example.infiniteduplicator.tile.TileEntityDuplicator.class, MODID + ":duplicator");
        NetworkRegistry.INSTANCE.registerGuiHandler(this, new GuiHandler());
        PROXY.preInit();
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        PROXY.init();
        GameRegistry.addShapedRecipe(
                new net.minecraft.util.ResourceLocation(MODID, "duplicator"), null,
                new net.minecraft.item.ItemStack(ModBlocks.DUPLICATOR),
                "DDD", " D ", 'D', net.minecraft.init.Blocks.DIRT);
    }

    @SubscribeEvent
    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        event.getRegistry().register(ModBlocks.DUPLICATOR);
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        IForgeRegistry<Item> registry = event.getRegistry();
        registry.register(new ItemBlock(ModBlocks.DUPLICATOR).setRegistryName(ModBlocks.DUPLICATOR.getRegistryName()));
    }

    public static final CreativeTabs TAB = new CreativeTabs(MODID) {
    @Override
    public ItemStack createIcon() {
        return new ItemStack(ModBlocks.DUPLICATOR);
    }
};
}
