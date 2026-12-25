package dev.happyfarm.client;

import dev.happyfarm.HappyFarm;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.api.distmarker.Dist;

@Mod.EventBusSubscriber(modid = HappyFarm.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class ClientInputEvents {
    @SubscribeEvent
    public static void onKeyInput(InputEvent.KeyInputEvent event) {
        while (ClientModEvents.OPEN_FARMS.consumeClick()) {
            Minecraft.getInstance().setScreen(new FarmsScreen());
        }
    }
}
