package com.example.infiniteduplicator.client;

import com.example.infiniteduplicator.container.ContainerDuplicator;
import com.example.infiniteduplicator.tile.TileEntityDuplicator;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.client.renderer.GlStateManager;

public class GuiDuplicator extends GuiContainer {
    public GuiDuplicator(InventoryPlayer player, TileEntityDuplicator tile) {
        super(new ContainerDuplicator(player, tile));
        xSize = 176;
        ySize = 166;
    }

    @Override protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
        drawDefaultBackground();
        int left = (width - xSize) / 2;
        int top = (height - ySize) / 2;
        drawRect(left, top, left + xSize, top + ySize, 0xFF383838);
        drawRect(left + 4, top + 4, left + xSize - 4, top + ySize - 4, 0xFF777777);
        drawRect(left + 5, top + 5, left + xSize - 5, top + ySize - 5, 0xFF3B3B3B);
        // Slot backgrounds must align with ContainerDuplicator slot coordinates.
        drawSlot(left + 43, top + 34);
        drawSlot(left + 115, top + 34);
        for (int row = 0; row < 3; row++)
            for (int col = 0; col < 9; col++)
                drawSlot(left + 7 + col * 18, top + 83 + row * 18);
        for (int col = 0; col < 9; col++)
            drawSlot(left + 7 + col * 18, top + 141);
        GlStateManager.color(1, 1, 1, 1);
    }

    private void drawSlot(int x, int y) {
        drawRect(x, y, x + 18, y + 18, 0xFF202020);
        drawRect(x + 1, y + 1, x + 17, y + 17, 0xFF8B8B8B);
        drawRect(x + 2, y + 2, x + 16, y + 16, 0xFF555555);
    }

    @Override protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
        fontRenderer.drawString("Infinite Duplicator", 8, 8, 0xFFFFFF);
        fontRenderer.drawString("Input", 42, 16, 0xFFFFFF);
        fontRenderer.drawString("Take", 116, 16, 0xFFFFFF);
        fontRenderer.drawString("Inventory", 8, 72, 0xFFFFFF);
        fontRenderer.drawString("Output is infinite", 58, 52, 0xAAFFAA);
    }
}
