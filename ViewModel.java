package com.phoenixlcx;

import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class ViewModel {
    public static float fireDrop() {
        return (float) ((100 - Math.clamp(Config.num("fire.h", 40), 0, 160)) / 100 * 0.5);
    }

    public static float scale(ItemStack stack) {
        String key = stack.is(Items.SHIELD) ? "shield" : stack.is(Items.TOTEM_OF_UNDYING) ? "totem"
                : stack.is(ItemTags.SWORDS) ? "sword" : stack.is(ItemTags.AXES) ? "axe" : "other";
        return (float) Math.clamp(Config.num("size." + key, 1), 0.3, 1.5);
    }
}
