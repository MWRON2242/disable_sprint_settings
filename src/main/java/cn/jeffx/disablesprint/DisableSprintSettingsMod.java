package cn.jeffx.disablesprint;

import cn.jeffx.disablesprint.network.ModNetwork;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;

@Mod(DisableSprintSettingsMod.MOD_ID)
public final class DisableSprintSettingsMod {
    public static final String MOD_ID = "disable_sprint_settings";

    public DisableSprintSettingsMod() {
        ModNetwork.initialize();
        MinecraftForge.EVENT_BUS.register(SprintGuard.class);
    }
}
