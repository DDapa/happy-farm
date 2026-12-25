package dev.happyfarm.network;

import dev.happyfarm.HappyFarm;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

public final class NetworkHandler {
    private static final String PROTOCOL_VERSION = "1";
    private static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(HappyFarm.MOD_ID, "main"),
            () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals,
            PROTOCOL_VERSION::equals
    );

    private static int packetId = 0;

    private NetworkHandler() {
    }

    public static void register() {
        CHANNEL.registerMessage(
                packetId++,
                OpenFarmsScreenPacket.class,
                OpenFarmsScreenPacket::encode,
                OpenFarmsScreenPacket::decode,
                OpenFarmsScreenPacket::handle
        );
    }

    public static void sendToPlayer(ServerPlayer player, OpenFarmsScreenPacket packet) {
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), packet);
    }
}
