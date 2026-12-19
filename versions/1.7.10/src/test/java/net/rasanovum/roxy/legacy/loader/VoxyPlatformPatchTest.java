package net.rasanovum.roxy.legacy.loader;

import static org.junit.Assert.*;

import org.junit.Test;

public class VoxyPlatformPatchTest {

    @Test
    public void mapsExactOwnersArraysAndNestedGenericDescriptors() {
        String block = "net/minecraft/world/level/block/state/BlockState";
        String state = VoxyPlatformPatch.BRIDGE + "BlockState";
        assertEquals(state, VoxyPlatformPatch.mapConstant(block));
        assertEquals(
            "(Ljava/util/List<L" + state + ";>;[L" + state + ";)L" + state + ";",
            VoxyPlatformPatch.mapConstant("(Ljava/util/List<L" + block + ";>;[L" + block + ";)L" + block + ";"));
        assertEquals(
            "L" + state + "<Ljava/lang/String;>;",
            VoxyPlatformPatch.mapConstant("L" + block + "<Ljava/lang/String;>;"));
        String other = "net/minecraft/world/level/block/state/BlockState0";
        assertSame(other, VoxyPlatformPatch.mapConstant(other));
    }
}
