/*	MIT License

	Copyright (c) 2020-present b0iizz

	Permission is hereby granted, free of charge, to any person obtaining a copy
	of this software and associated documentation files (the "Software"), to deal
	in the Software without restriction, including without limitation the rights
	to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
	copies of the Software, and to permit persons to whom the Software is
	furnished to do so, subject to the following conditions:

	The above copyright notice and this permission notice shall be included in all
	copies or substantial portions of the Software.

	THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
	IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
	FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
	AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
	LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
	OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
	SOFTWARE.
*/
package me.b0iizz.advancednbttooltip.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import me.b0iizz.advancednbttooltip.AdvancedNBTTooltips;
import me.b0iizz.advancednbttooltip.config.ConfigManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.*;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

import java.util.ArrayList;
import java.util.List;

public class HudTooltipRenderer {
    public enum HudTooltipPosition {
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT
    }

    public enum HudTooltipZIndex {
        TOP,
        BOTTOM
    }

    public static void render(DrawContext context) {
        if (!ConfigManager.isHudRenderingEnabled()) return;

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null) return;
        if (client.options.hudHidden) return;
        if (client.currentScreen != null) return;

        HitResult hitResult = client.crosshairTarget;
        if (hitResult == null || hitResult.getType() != HitResult.Type.ENTITY) return;

        EntityHitResult entityHitResult = (EntityHitResult) hitResult;
        Entity entity = entityHitResult.getEntity();

        ItemStack stack = ItemStack.EMPTY;
        boolean shouldRender = false;

        if (entity instanceof ItemEntity itemEntity && ConfigManager.getDroppedItemToggle()) {
            stack = itemEntity.getStack();
            shouldRender = true;
        } else if (entity instanceof ItemFrameEntity itemFrame && ConfigManager.getItemFrameToggle()) {
            stack = itemFrame.getHeldItemStack();
            shouldRender = true;
        } else if (entity instanceof ArmorStandEntity armorStand && ConfigManager.getArmorStandToggle()) {
            stack = armorStand.getMainHandStack();
            if (stack.isEmpty()) {
                for (ItemStack s : armorStand.getArmorItems()) {
                    if (!s.isEmpty()) {
                        stack = s;
                        break;
                    }
                }
            }
            shouldRender = !stack.isEmpty();
        }

        if (!shouldRender || stack.isEmpty()) return;

        NbtCompound tag = stack.getNbt();
        if (tag == null) return;

        List<Text> lines = new ArrayList<>();
        lines.add(Text.literal(stack.getName().getString()).formatted(net.minecraft.util.Formatting.WHITE));

        List<Text> nbtLines = TooltipHandler.getNBTTooltipLines(tag, 0);
        int lineLimit = ConfigManager.getHudTooltipLineLimt();
        if (nbtLines.size() > lineLimit) {
            nbtLines = nbtLines.subList(0, lineLimit);
            nbtLines.add(Text.literal("... ").formatted(net.minecraft.util.Formatting.GRAY));
        }
        lines.addAll(nbtLines);

        if (lines.isEmpty()) return;

        renderTooltip(context, lines);
    }

    private static void renderTooltip(DrawContext context, List<Text> lines) {
        MinecraftClient client = MinecraftClient.getInstance();
        TextRenderer textRenderer = client.textRenderer;
        MatrixStack matrices = context.getMatrices();

        int maxWidth = lines.stream().mapToInt(textRenderer::getWidth).max().orElse(0);
        int lineHeight = textRenderer.fontHeight;
        int padding = 4;
        int width = maxWidth + padding * 2;
        int height = lines.size() * lineHeight + padding * 2;

        int screenWidth = client.getWindow().getScaledWidth();
        int screenHeight = client.getWindow().getScaledHeight();

        int x, y;
        HudTooltipPosition position = ConfigManager.getHudTooltipPosition();

        switch (position) {
            case TOP_LEFT:
                x = 10;
                y = 10;
                break;
            case TOP_RIGHT:
                x = screenWidth - width - 10;
                y = 10;
                break;
            case BOTTOM_LEFT:
                x = 10;
                y = screenHeight - height - 10;
                break;
            case BOTTOM_RIGHT:
            default:
                x = screenWidth - width - 10;
                y = screenHeight - height - 10;
                break;
        }

        matrices.push();

        int color = ConfigManager.getHudTooltipColor();
        int alpha = 0xE0;
        int bgColor = (alpha << 24) | (color & 0xFFFFFF);

        context.fill(x, y, x + width, y + height, bgColor);
        context.fill(x, y, x + width, y + 1, 0xFF000000 | (color & 0xFFFFFF));
        context.fill(x, y + height - 1, x + width, y + height, 0xFF000000 | (color & 0xFFFFFF));
        context.fill(x, y, x + 1, y + height, 0xFF000000 | (color & 0xFFFFFF));
        context.fill(x + width - 1, y, x + width, y + height, 0xFF000000 | (color & 0xFFFFFF));

        int textX = x + padding;
        int textY = y + padding;

        for (Text line : lines) {
            context.drawText(textRenderer, line, textX, textY, 0xFFFFFFFF, false);
            textY += lineHeight;
        }

        matrices.pop();
    }
}