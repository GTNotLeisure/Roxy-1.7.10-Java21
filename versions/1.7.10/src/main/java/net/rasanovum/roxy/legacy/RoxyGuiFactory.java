package net.rasanovum.roxy.legacy;

import java.util.List;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import net.rasanovum.roxy.legacy.terrain.ModernTerrain;

import com.gtnewhorizon.gtnhlib.config.ConfigurationManager;
import com.gtnewhorizon.gtnhlib.config.SimpleGuiFactory;

import cpw.mods.fml.client.config.DummyConfigElement;
import cpw.mods.fml.client.config.GuiConfig;
import cpw.mods.fml.client.config.IConfigElement;

public class RoxyGuiFactory implements SimpleGuiFactory {

    @Override
    public Class<? extends GuiScreen> mainConfigGuiClass() {
        return Screen.class;
    }

    public static class Screen extends GuiConfig {

        public Screen(GuiScreen parent) {
            super(parent, elements(), RoxyLegacy.ID, false, false, I18n.format("roxy.config.title"));
        }

        @SuppressWarnings({ "rawtypes", "unchecked" })
        private static List<IConfigElement> elements() {
            List<IConfigElement> fields = ConfigurationManager.getConfigElements(RoxyConfig.class);
            fields.replaceAll(field -> "distanceChunks".equals(field.getName()) ? new Distance(field) : field);
            return fields;
        }
    }

    // Display the active renderer limit without overwriting a longer saved distance when only toggling the HUD.
    private static class Distance extends DummyConfigElement<Object> {

        private final IConfigElement<Object> field;

        private Distance(IConfigElement<Object> field) {
            super(
                field.getName(),
                field.getDefault(),
                field.getType(),
                field.getLanguageKey(),
                field.getMinValue(),
                ModernTerrain.INSTANCE.maximumDistance());
            this.field = field;
            value = ModernTerrain.INSTANCE.distance();
        }

        @Override
        public void set(Object value) {
            field.set(value);
            this.value = field.get();
        }

        @Override
        public void setToDefault() {
            set(defaultValue);
        }
    }
}
