package dev.happyfarm;

import dev.happyfarm.network.NetworkHandler;
import net.minecraftforge.fml.common.Mod;

@Mod(HappyFarm.MOD_ID)
public class HappyFarm {
    public static final String MOD_ID = "happyfarm";

    public HappyFarm() {
        NetworkHandler.register();
    }
}
