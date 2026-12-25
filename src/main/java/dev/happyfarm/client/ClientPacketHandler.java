package dev.happyfarm.client;

import net.minecraft.client.Minecraft;

public final class ClientPacketHandler {
    private ClientPacketHandler() {
    }

    public static void openFarmsScreen() {
        Minecraft.getInstance().setScreen(new FarmsScreen());
    }
}
