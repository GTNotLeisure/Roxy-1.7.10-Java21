package net.rasanovum.roxy.legacy.modern;

import net.rasanovum.roxy.legacy.bridge.LegacyModelInputs;
import net.rasanovum.roxy.legacy.bridge.ModelSnapshot;

/** Stable legacy state identity; full metadata is retained, including EndlessIDs extensions. */
public record BlockState(String name, int metadata, int opacity, boolean observed, String appearance) {

    public BlockState(String name, int metadata, int opacity, boolean observed) {
        this(name, metadata, opacity, observed, "");
    }

    public BlockState(String name, int metadata, int opacity) {
        this(name, metadata, opacity, false);
    }

    public BlockState {
        if (name == null || name.isEmpty()
            || name.length() > 256
            || metadata < 0
            || metadata > 65535
            || opacity < 0
            || opacity > 15) throw new IllegalArgumentException("Invalid legacy state");
    }

    public boolean isAir() {
        return name.equals("minecraft:air");
    }

    public ModelSnapshot input() {
        return LegacyModelInputs.get(name, metadata, appearance);
    }

    public PlatformTypes.Block getBlock() {
        ModelSnapshot input = input();
        if (input.fluid) return new PlatformTypes.LiquidBlock(this);
        return new PlatformTypes.Block(this);
    }

    public PlatformTypes.Fluid getFluidState() {
        return new PlatformTypes.Fluid(this);
    }

    public boolean is(PlatformTypes.TagKey tag) {
        return tag == PlatformTypes.BlockTags.LEAVES && input().leaves;
    }

    public boolean hasBlockEntity() {
        return false;
    }

    public boolean emissiveRendering() {
        return false;
    }

    public int getLightEmission() {
        return input().emission;
    }

    public boolean skipRendering(BlockState adjacent, PlatformTypes.Direction direction) {
        return equals(adjacent) && (input().fluid || input().translucent);
    }
}
