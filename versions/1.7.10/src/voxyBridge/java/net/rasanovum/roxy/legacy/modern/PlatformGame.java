package net.rasanovum.roxy.legacy.modern;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

import org.joml.Matrix4f;

public class PlatformGame {

    public static int renderDistance = 8;
    public static int mipLevels;
    public static float partialTick;
    public static final Matrix4f projection = new Matrix4f();
    public static Path gameDirectory;
    private static final PlatformTypes.BlockColor TINT = (state, world, position) -> world.getBlockTint(
        position,
        (biome, x, z) -> state.input()
            .colour(biome.id()));

    private static final PlatformGame INSTANCE = new PlatformGame();
    public final World level = new World();
    public final Options options = new Options();
    public final Renderer gameRenderer = new Renderer();
    public final LevelRenderer levelRenderer = new LevelRenderer();
    public final Gui gui = new Gui();
    private final Textures textures = new Textures();
    private final Colours colours = new Colours();

    public static PlatformGame getInstance() {
        return INSTANCE;
    }

    public Textures getTextureManager() {
        return textures;
    }

    public Colours getBlockColors() {
        return colours;
    }

    public static class Gui {

        public Chat chatListener() {
            return new Chat();
        }
    }

    public int getFps() {
        return 60;
    }

    public static class Options {

        private final Option distance = new Option();

        public int getEffectiveRenderDistance() {
            return renderDistance;
        }

        public Option renderDistance() {
            return distance;
        }
    }

    public static class Option {

        public Object get() {
            return renderDistance;
        }
    }

    public static class LevelRenderer {
    }

    public static class Renderer {

        private final GameRenderState state = new GameRenderState();

        public GameRenderState gameRenderState() {
            return state;
        }
    }

    public static class GameRenderState {

        public final LevelRenderState levelRenderState = new LevelRenderState();
    }

    public static class LevelRenderState {

        public final CameraRenderState cameraRenderState = new CameraRenderState();
    }

    public static class CameraRenderState {

        public final Matrix4f projectionMatrix = projection;
    }

    public static class World {

        public int getMaxSectionY() {
            return 16;
        }

        public int getMinSectionY() {
            return 0;
        }

        public RegistryAccess registryAccess() {
            return key -> new BiomeRegistry();
        }

        public PlatformTypes.CardinalLighting cardinalLighting() {
            return PlatformTypes.CardinalLighting.DEFAULT;
        }
    }

    public static class Texture {
    }

    public static class Atlas extends Texture {

        public final int maxMipLevel = mipLevels;
    }

    public static class Textures {

        public Texture getTexture(ResourceId id) {
            return new Atlas();
        }
    }

    public interface Text {

        static PlainText literal(String value) {
            return new PlainText(value);
        }
    }

    public record PlainText(String value) implements Text {}

    public static class Chat {

        public void handleSystemMessage(Text text, boolean overlay) {
            PlatformLog.warn(text);
        }
    }

    public record Key(String name) {}

    public record Biome(int id) {}

    public static class Biomes {

        public static final Key PLAINS = new Key("minecraft:plains");
    }

    public static class Registries {

        public static final Key BIOME = new Key("minecraft:worldgen/biome");
    }

    public record Holder(Object value) {}

    public interface Registry {

        Object getValue(Key key);

        Optional<Holder> get(ResourceId name);
    }

    public interface RegistryAccess {

        Registry lookupOrThrow(Key key);
    }

    public static class BiomeRegistry implements Registry {

        public Object getValue(Key key) {
            return new Biome(1);
        }

        public Optional<Holder> get(ResourceId name) {
            if (name.toString()
                .equals("minecraft:plains")) return Optional.of(new Holder(new Biome(1)));
            if (name.namespace()
                .equals("gtnh")
                && name.path()
                    .startsWith("biome/"))
                return Optional.of(
                    new Holder(
                        new Biome(
                            Integer.parseInt(
                                name.path()
                                    .substring(6)))));
            return Optional.empty();
        }
    }

    public static class Colours {

        private static final List<PlatformTypes.BlockColor> SOURCES = List.of(TINT);

        public List<PlatformTypes.BlockColor> getTintSources(BlockState state) {
            return SOURCES;
        }
    }

    public ModelManager getModelManager() {
        return ModelManager.INSTANCE;
    }

    public static class ModelManager {

        private static final ModelManager INSTANCE = new ModelManager();
        private final FluidModels fluids = new FluidModels();

        public FluidModels getFluidStateModelSet() {
            return fluids;
        }
    }

    public static class FluidModels {

        private final FluidModel model = new FluidModel(TINT);

        public FluidModel get(PlatformTypes.Fluid fluid) {
            return model;
        }
    }

    public record FluidModel(PlatformTypes.BlockColor tintSource) {}

    public static class FluidRenderer {

        public FluidRenderer(FluidModels models) {}
    }
}
