package com.skelly.excamate.client;

import com.mojang.blaze3d.platform.InputConstants;
import com.skelly.excamate.ExcaMate;
import com.skelly.excamate.ExcaMateNetworking;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionResult;

public class ExcaMateClient implements ClientModInitializer {
    private static final String VEIN_MINE_KEY_TRANSLATION = "key.excamate.vein_mine";
    private static final String CYCLE_MODE_KEY_TRANSLATION = "key.excamate.cycle_mode";
    private static final int DEFAULT_VEIN_MINE_KEY = InputConstants.KEY_V;
    private static final int DEFAULT_CYCLE_MODE_KEY = InputConstants.KEY_B;

    public static KeyMapping veinMineKey;
    public static KeyMapping cycleModeKey;
    private static boolean lastSentVeinMineKeyDown;

    @Override
    public void onInitializeClient() {
        KeyMapping.Category category = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath(ExcaMate.MOD_ID, "controls")
        );

        veinMineKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
            VEIN_MINE_KEY_TRANSLATION,
            DEFAULT_VEIN_MINE_KEY,
            category
        ));
        cycleModeKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
            CYCLE_MODE_KEY_TRANSLATION,
            DEFAULT_CYCLE_MODE_KEY,
            category
        ));

        // An instant break can reach the server before the end-of-tick key update.
        AttackBlockCallback.EVENT.register((player, level, hand, pos, direction) -> {
            if (level.isClientSide()) syncVeinMineKey();
            return InteractionResult.PASS;
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || client.getConnection() == null) {
                lastSentVeinMineKeyDown = false;
                return;
            }

            syncVeinMineKey();

            while (cycleModeKey.consumeClick()) {
                ClientPlayNetworking.send(new ExcaMateNetworking.CycleModePayload());
            }
        });
    }

    private static void syncVeinMineKey() {
        boolean isKeyDown = veinMineKey.isDown();
        if (isKeyDown != lastSentVeinMineKeyDown
            && ClientPlayNetworking.canSend(ExcaMateNetworking.VeinKeyStatePayload.TYPE)) {
            ClientPlayNetworking.send(new ExcaMateNetworking.VeinKeyStatePayload(isKeyDown));
            lastSentVeinMineKeyDown = isKeyDown;
        }
    }
}
