package dev.happyfarm.events;

import dev.happyfarm.HappyFarm;
import dev.happyfarm.network.NetworkHandler;
import dev.happyfarm.network.OpenFarmsScreenPacket;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = HappyFarm.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class FarmCommands {
    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(
                Commands.literal("farms")
                        .executes(context -> {
                            ServerPlayer player = context.getSource().getPlayerOrException();
                            NetworkHandler.sendToPlayer(player, new OpenFarmsScreenPacket());
                            return 1;
                        })
        );
    }
}
