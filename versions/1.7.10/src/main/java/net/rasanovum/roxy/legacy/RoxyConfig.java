package net.rasanovum.roxy.legacy;

import com.gtnewhorizon.gtnhlib.config.Config;

@Config(modid = RoxyLegacy.ID, category = "voxy", categoryCulling = false)
public class RoxyConfig {

    @Config.Order(0)
    @Config.LangKey("roxy.config.enabled")
    @Config.Comment("Render distant terrain using the separate external Voxy JAR.")
    @Config.DefaultBoolean(true)
    public static boolean enabled;

    @Config.Order(1)
    @Config.LangKey("roxy.config.distanceChunks")
    @Config.Comment("Maximum Voxy terrain distance in chunks. Standalone Roxy uses up to 128 chunks.")
    @Config.DefaultInt(64)
    @Config.RangeInt(min = 8, max = 256)
    public static int distanceChunks;

    @Config.Order(2)
    @Config.LangKey("roxy.config.hud")
    @Config.Comment("Show Voxy status outside the debug screen.")
    @Config.DefaultBoolean(false)
    public static boolean hud;

    private RoxyConfig() {}
}
