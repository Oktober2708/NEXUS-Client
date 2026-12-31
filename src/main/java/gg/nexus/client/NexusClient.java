package gg.nexus.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

public final class NexusClient implements ClientModInitializer {
    private static final KeyMapping.Category CATEGORY =
            KeyMapping.Category.register(Identifier.fromNamespaceAndPath("nexus", "main"));

    private static final KeyMapping OPEN_GUI =
            new KeyMapping("key.nexus.open_gui", InputConstants.KEY_RIGHT_SHIFT, CATEGORY);

    @Override
    public void onInitializeClient() {
        NexusConfig.load();
        KeyMappingHelper.registerKeyMapping(OPEN_GUI);

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (OPEN_GUI.consumeClick()) {
                if (client.player != null) {
                    client.gui.setScreen(new NexusScreen());
                }
            }
        });
    }
}
