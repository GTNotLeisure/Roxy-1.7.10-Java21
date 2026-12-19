package net.rasanovum.roxy.legacy.modern;

import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionfc;

public class PlatformTypes {

    public static class MathHelper {

        public static int floor(double value) {
            return (int) Math.floor(value);
        }
    }

    private PlatformTypes() {}

    public interface VertexConsumer {
    }

    public record Position(int x, int y, int z) {

        public static final Position ZERO = new Position(0, 0, 0);
    }

    public interface TintGetter {

        int getBlockTint(Position position, ColorResolver resolver);
    }

    public interface ColorResolver {

        int getColor(PlatformGame.Biome biome, double x, double z);
    }

    public interface BlockColor {

        int colorInWorld(BlockState state, TintGetter world, Position position);
    }

    public static class BlockEntity {
    }

    public static class LightEngine {

        public static final LightEngine EMPTY = new LightEngine();
    }

    public record CardinalLighting(float down, float up, float north, float east) {

        public static final CardinalLighting DEFAULT = new CardinalLighting(.5f, 1f, .8f, .6f);
    }

    public record TagKey(String name) {}

    public static class BlockTags {

        public static final TagKey LEAVES = new TagKey("leaves");
    }

    public static class LightLayer {
    }

    public enum Layer {

        SOLID,
        CUTOUT,
        TRANSLUCENT
    }

    public static class Block {

        public final BlockState state;

        public Block(BlockState state) {
            this.state = state;
        }

        public BlockState defaultBlockState() {
            return state;
        }

        public BlockState withPropertiesOf(BlockState other) {
            return other;
        }
    }

    public static class LiquidBlock extends Block {

        public LiquidBlock(BlockState state) {
            super(state);
        }
    }

    public static class StairBlock extends Block {

        public final BlockState baseState;

        public StairBlock(BlockState state) {
            super(state);
            baseState = state;
        }
    }

    public record Fluid(BlockState state) {

        public boolean isEmpty() {
            return !state.input().fluid;
        }

        public BlockState createLegacyBlock() {
            return state;
        }
    }

    public enum Direction {

        DOWN,
        UP,
        NORTH,
        SOUTH,
        WEST,
        EAST;

        public int get3DDataValue() {
            return ordinal();
        }
    }

    public static class PoseStack {

        private final Pose pose = new Pose();

        public void translate(float x, float y, float z) {
            pose.matrix.translate(x, y, z);
        }

        public void rotate(Quaternionfc rotation) {
            pose.matrix.rotate(rotation);
            // Cardinal face rotations must stay exact; tiny quaternion errors leave diagonal pixel cracks.
            float[] values = pose.matrix.get(new float[16]);
            for (int i = 0; i < 12; i++) {
                if (Math.abs(values[i]) < 0.000001f) values[i] = 0;
                else if (Math.abs(values[i] - 1) < 0.000001f) values[i] = 1;
                else if (Math.abs(values[i] + 1) < 0.000001f) values[i] = -1;
            }
            pose.matrix.set(values);
        }

        public void mulPose(Matrix4fc matrix) {
            pose.matrix.mul(matrix);
        }

        public Pose last() {
            return pose;
        }
    }

    public static class Pose {

        private final Matrix4f matrix = new Matrix4f();

        public Matrix4f pose() {
            return matrix;
        }
    }

    public static class ColorMixer {

        private ColorMixer() {}

        public static int mix(int a, int b, int weight) {
            int result = 0;
            for (int shift = 0; shift < 32; shift += 8) {
                int channel = (((a >>> shift) & 255) * weight + ((b >>> shift) & 255) * (256 - weight)) >>> 8;
                result |= channel << shift;
            }
            return result;
        }
    }
}
