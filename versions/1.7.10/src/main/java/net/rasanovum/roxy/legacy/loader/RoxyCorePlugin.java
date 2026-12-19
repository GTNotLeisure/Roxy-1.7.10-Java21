package net.rasanovum.roxy.legacy.loader;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Map;

import cpw.mods.fml.relauncher.IFMLLoadingPlugin;

/** Installs only the legacy render-phase handoff; Voxy remains external. */
@IFMLLoadingPlugin.MCVersion("1.7.10")
@IFMLLoadingPlugin.SortingIndex(1001)
@IFMLLoadingPlugin.TransformerExclusions({ "net.rasanovum.roxy.legacy.loader." })
public class RoxyCorePlugin implements IFMLLoadingPlugin {

    private static volatile Path voxyJar;

    public static Path voxyJar() {
        return voxyJar;
    }

    public String[] getASMTransformerClass() {
        return new String[] { RenderPhaseTransformer.class.getName(), ChunkArrivalTransformer.class.getName(),
            ShaderPhaseTransformer.class.getName() };
    }

    public String getModContainerClass() {
        return voxyJar != null ? "net.rasanovum.roxy.legacy.VoxyModContainer" : null;
    }

    public String getSetupClass() {
        return null;
    }

    public void injectData(Map<String, Object> data) {
        Object location = data == null ? null : data.get("mcLocation");
        if (!(location instanceof File)) {
            voxyJar = null;
            return;
        }
        try {
            voxyJar = VoxyJarLocator.find(((File) location).toPath());
        } catch (IOException | RuntimeException ignored) {
            voxyJar = null;
        }
    }

    public String getAccessTransformerClass() {
        return null;
    }
}
