package net.rasanovum.roxy.legacy;

import net.minecraftforge.client.ClientCommandHandler;
import net.rasanovum.roxy.legacy.terrain.ModernTerrain;

import org.apache.logging.log4j.LogManager;

import com.gtnewhorizon.gtnhlib.config.ConfigurationManager;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

@Mod(
        modid = RoxyLegacy.ID,
    name = "Roxy GTNH",
    version = Tags.VERSION,
    acceptedMinecraftVersions = "[1.7.10]",
        guiFactory = "net.rasanovum.roxy.legacy.RoxyGuiFactory",
        dependencies = "required-after:gtnhlib@[0.11.46,)",
    acceptableRemoteVersions = "*")
public class RoxyLegacy {

    public static final String ID = "roxy";

    @Mod.EventHandler
    @SideOnly(Side.CLIENT)
    public void preInit(FMLPreInitializationEvent event) {
        ConfigurationManager.registerConfig(RoxyConfig.class);
    }

    @Mod.EventHandler
    @SideOnly(Side.CLIENT)
    public void init(FMLInitializationEvent event) {
        ClientCommandHandler.instance.registerCommand(new RoxyProbeCommand());
        ModernTerrain.INSTANCE.initialize();
        LogManager.getLogger("Roxy")
                .info("Roxy initialized. Use /roxy config for settings or /roxy status for diagnostics.");
    }
}
