package com.phoenixlcx;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;

// Yankılı menü sesi ve Phoenix kılıç paketi
public class FX {
    private static int echo = -1;
    private static float base;

    static void init() {
        ResourceManagerHelper.registerBuiltinResourcePack(Identifier.fromNamespaceAndPath("phoenixlcx", "phoenix_sword"),
                FabricLoader.getInstance().getModContainer("phoenixlcx").orElseThrow(),
                Component.literal("Phoenix Sword"), ResourcePackActivationType.NORMAL);
        // Yankı: aynı sesi giderek kısılan tekrarlarla çal
        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            if (echo < 0) return;
            if (echo % 3 == 0) play(base * (1 - echo * 0.012f), 0.6f * (float) Math.pow(0.55, echo / 3));
            echo = echo >= 9 ? -1 : echo + 1;
        });
    }

    static void sound(boolean open) {
        if (!Config.on("sounds", true)) return;
        base = open ? 1.25f : 0.75f;
        echo = 0;
    }

    private static void play(float pitch, float volume) {
        Minecraft.getInstance().getSoundManager().play(
                SimpleSoundInstance.forUI(SoundEvents.AMETHYST_BLOCK_CHIME, pitch, volume));
    }

    static boolean swordOn() {
        return Minecraft.getInstance().getResourcePackRepository().getSelectedIds().stream()
                .anyMatch(id -> id.contains("phoenix_sword"));
    }

    static void toggleSword() {
        var mc = Minecraft.getInstance();
        var repo = mc.getResourcePackRepository();
        boolean on = swordOn();
        for (String id : repo.getAvailableIds()) {
            if (!id.contains("phoenix_sword")) continue;
            if (on) repo.removePack(id); else repo.addPack(id);
            mc.options.updateResourcePacks(repo);
        }
    }
}
