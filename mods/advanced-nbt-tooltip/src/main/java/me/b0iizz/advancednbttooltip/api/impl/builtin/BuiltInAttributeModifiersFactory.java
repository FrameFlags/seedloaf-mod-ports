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
package me.b0iizz.advancednbttooltip.api.impl.builtin;

import me.b0iizz.advancednbttooltip.api.JsonTooltips;
import me.b0iizz.advancednbttooltip.api.TooltipFactory;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.item.Item;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;

import java.util.*;

public class BuiltInAttributeModifiersFactory implements TooltipFactory {

    @Override
    public String getCode() {
        return "builtin_attribute_modifiers";
    }

    @Override
    public List<Text> getTooltipText(Item item, NbtCompound tag, TooltipContext context) {
        NbtList modifiersList = tag.getList("AttributeModifiers", 10);
        if (modifiersList.isEmpty()) return Collections.emptyList();

        List<Text> lines = new ArrayList<>();
        lines.add(Text.translatable("text.advancednbttooltip.tooltip.attribute_modifiers").formatted(Formatting.GRAY));

        for (int i = 0; i < modifiersList.size(); i++) {
            NbtCompound modifierTag = modifiersList.getCompound(i);
            String attributeId = modifierTag.getString("AttributeName");
            String name = modifierTag.getString("Name");
            double amount = modifierTag.getDouble("Amount");
            int operation = modifierTag.getInt("Operation");
            int slot = modifierTag.getInt("Slot");
            UUID uuid = modifierTag.getUuid("UUID");

            EntityAttribute attribute = Registries.ATTRIBUTE.get(Identifier.tryParse(attributeId));
            if (attribute == null) continue;

            Text attributeName = Text.translatable(attribute.getTranslationKey());
            Text modifierName = Text.literal(name);
            
            String operationStr = switch (operation) {
                case 0 -> "+";
                case 1 -> "+%";
                case 2 -> "x";
                default -> "?";
            };

            Text line = Text.literal("  ")
                .append(attributeName.formatted(Formatting.BLUE))
                .append(Text.literal(": ").formatted(Formatting.GRAY))
                .append(modifierName.formatted(Formatting.WHITE))
                .append(Text.literal(" ").formatted(Formatting.GRAY))
                .append(Text.literal(operationStr + amount).formatted(Formatting.GREEN));

            lines.add(line);
        }

        return lines;
    }

    public static void register() {
        JsonTooltips.registerFactory(new BuiltInAttributeModifiersFactory());
    }
}