package dev.happyfarm.network;

import dev.happyfarm.client.ClientPacketHandler;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class OpenFarmsScreenPacket {
    public static void encode(OpenFarmsScreenPacket message, FriendlyByteBuf buffer) {
    }

    public static OpenFarmsScreenPacket decode(FriendlyByteBuf buffer) {
        return new OpenFarmsScreenPacket();
    }

    public static void handle(OpenFarmsScreenPacket message, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> ClientPacketHandler.openFarmsScreen());
        context.setPacketHandled(true);
    }
}
