package me.b0iizz.advancednbttooltip;

import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import java.util.List;

public abstract class CustomTooltip {
    private final String name;

    protected CustomTooltip(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract boolean isEnabled(ItemStack stack);

    public abstract void appendTooltip(ItemStack stack, List<Text> lines);
}
