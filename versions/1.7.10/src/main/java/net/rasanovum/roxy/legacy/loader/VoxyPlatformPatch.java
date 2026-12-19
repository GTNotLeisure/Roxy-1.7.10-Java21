package net.rasanovum.roxy.legacy.loader;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

public class VoxyPlatformPatch {

    static final String BRIDGE = "net/rasanovum/roxy/legacy/modern/";
    private static final Map<String, String> TYPES = new LinkedHashMap<String, String>();

    static {
        TYPES.put("me/cortex/voxy/common/world/other/Mapper$StateEntry", BRIDGE + "WorldMapper$StateEntry");
        TYPES.put("me/cortex/voxy/common/world/other/Mapper$BiomeEntry", BRIDGE + "WorldMapper$BiomeEntry");
        TYPES.put("me/cortex/voxy/common/world/other/Mapper", BRIDGE + "WorldMapper");
        TYPES.put("me/cortex/voxy/commonImpl/VoxyCommon", BRIDGE + "PlatformFlags");
        TYPES.put("me/cortex/voxy/common/Logger", BRIDGE + "PlatformLog");
        TYPES.put("net/minecraft/world/level/block/state/BlockState", BRIDGE + "BlockState");
        TYPES.put("net/minecraft/resources/Identifier", BRIDGE + "ResourceId");
        TYPES.put("net/minecraft/util/ARGB", BRIDGE + "ColourSpace");
        TYPES.put("net/caffeinemc/mods/sodium/client/util/color/ColorSRGB", BRIDGE + "ColourSpace");
        platform("net/caffeinemc/mods/sodium/api/util/ColorMixer", "ColorMixer");
        platform("com/mojang/blaze3d/vertex/PoseStack$Pose", "Pose");
        platform("com/mojang/blaze3d/vertex/PoseStack", "PoseStack");
        platform("com/mojang/blaze3d/vertex/VertexConsumer", "VertexConsumer");
        platform("net/minecraft/client/renderer/chunk/ChunkSectionLayer", "Layer");
        platform("net/minecraft/world/level/block/Block", "Block");
        platform("net/minecraft/world/level/block/LiquidBlock", "LiquidBlock");
        platform("net/minecraft/world/level/block/StairBlock", "StairBlock");
        platform("net/minecraft/world/level/material/FluidState", "Fluid");
        platform("net/minecraft/core/Direction", "Direction");
        platform("net/minecraft/core/BlockPos", "Position");
        platform("net/minecraft/util/Mth", "MathHelper");
        platform("net/minecraft/client/renderer/block/BlockAndTintGetter", "TintGetter");
        platform("net/minecraft/world/level/ColorResolver", "ColorResolver");
        platform("net/minecraft/client/color/block/BlockTintSource", "BlockColor");
        platform("net/minecraft/world/level/block/entity/BlockEntity", "BlockEntity");
        platform("net/minecraft/world/level/lighting/LevelLightEngine", "LightEngine");
        platform("net/minecraft/world/level/LightLayer", "LightLayer");
        platform("net/minecraft/world/level/CardinalLighting", "CardinalLighting");
        platform("net/minecraft/tags/BlockTags", "BlockTags");
        platform("net/minecraft/tags/TagKey", "TagKey");
        TYPES.put("net/minecraft/client/Minecraft", BRIDGE + "PlatformGame");
        game("client/Options", "Options");
        game("client/OptionInstance", "Option");
        game("client/renderer/LevelRenderer", "LevelRenderer");
        game("client/renderer/GameRenderer", "Renderer");
        game("client/renderer/state/GameRenderState", "GameRenderState");
        game("client/renderer/state/level/LevelRenderState", "LevelRenderState");
        game("client/renderer/state/level/CameraRenderState", "CameraRenderState");
        game("client/multiplayer/ClientLevel", "World");
        game("client/renderer/texture/AbstractTexture", "Texture");
        game("client/renderer/texture/TextureAtlas", "Atlas");
        game("client/renderer/texture/TextureManager", "Textures");
        game("network/chat/Component", "Text");
        game("network/chat/MutableComponent", "PlainText");
        game("client/gui/Gui", "Gui");
        game("client/multiplayer/chat/ChatListener", "Chat");
        game("resources/ResourceKey", "Key");
        game("world/level/biome/Biome", "Biome");
        game("world/level/biome/Biomes", "Biomes");
        game("core/registries/Registries", "Registries");
        game("core/Holder$Reference", "Holder");
        game("core/Registry", "Registry");
        game("core/RegistryAccess", "RegistryAccess");
        game("client/color/block/BlockColors", "Colours");
        game("client/resources/model/ModelManager", "ModelManager");
        game("client/renderer/block/FluidStateModelSet", "FluidModels");
        game("client/renderer/block/FluidModel", "FluidModel");
        game("client/renderer/block/FluidRenderer", "FluidRenderer");
        TYPES.put("me/cortex/voxy/client/VoxyClient", BRIDGE + "PlatformClient");
        TYPES.put("me/cortex/voxy/client/core/rendering/util/LightMapHelper", BRIDGE + "PlatformLightmap");
        TYPES.put("me/cortex/voxy/client/config/VoxyConfig", BRIDGE + "PlatformConfig");
        TYPES.put("me/cortex/voxy/client/core/RenderPipelineFactory", BRIDGE + "ShaderPipelineFactory");
        for (String nested : new String[] { "$StructLayout", "$ImageSet", "$SSBOSet", "" }) TYPES.put(
            "me/cortex/voxy/client/iris/IrisVoxyRenderPipelineData" + nested,
            BRIDGE + "ShaderPipelineData" + nested);
        TYPES.put("net/irisshaders/iris/shaderpack/materialmap/WorldRenderingSettings", BRIDGE + "ShaderMaterials");
        TYPES.put("net/irisshaders/iris/shaderpack/ShaderPack", "net/coderbot/iris/shaderpack/ShaderPack");
        TYPES.put(
            "net/irisshaders/iris/shaderpack/include/AbsolutePackPath",
            "net/coderbot/iris/shaderpack/include/AbsolutePackPath");
        TYPES.put("me/cortex/voxy/client/core/util/IrisUtil", BRIDGE + "PlatformClient$Iris");
        TYPES.put("net/fabricmc/loader/api/FabricLoader", BRIDGE + "PlatformClient$Fabric");
        TYPES.put("com/mojang/renderpearl/backend/opengl/GlStateManager", BRIDGE + "PlatformClient$GLState");
        TYPES.put("net/caffeinemc/mods/sodium/client/util/FogParameters", BRIDGE + "PlatformClient$Fog");
    }

    private static void platform(String original, String nested) {
        TYPES.put(original, BRIDGE + "PlatformTypes$" + nested);
    }

    private static void game(String name, String nested) {
        TYPES.put("net/minecraft/" + name, BRIDGE + "PlatformGame$" + nested);
    }

    private VoxyPlatformPatch() {}

    static String mappedClass(String name) {
        String mapped = TYPES.get(name.replace('.', '/'));
        return mapped == null ? name : mapped.replace('/', '.');
    }

    static String mapConstant(String value) {
        String mapped = TYPES.get(value);
        if (mapped != null) return mapped;
        StringBuilder result = null;
        int copied = 0;
        for (int start = value.indexOf('L'); start >= 0; start = value.indexOf('L', start + 1)) {
            int name = start + 1;
            if (!(value.startsWith("net/", name) || value.startsWith("me/", name) || value.startsWith("com/", name)))
                continue;
            int end = name;
            while (end < value.length() && value.charAt(end) != ';' && value.charAt(end) != '<') end++;
            if (end == value.length()) break;
            mapped = TYPES.get(value.substring(name, end));
            if (mapped == null) continue;
            if (result == null) result = new StringBuilder(value.length() + 32);
            result.append(value, copied, name)
                .append(mapped);
            copied = end;
            start = end - 1;
        }
        return result == null ? value
            : result.append(value, copied, value.length())
                .toString();
    }

    static byte[] apply(byte[] source) throws IOException {
        DataInputStream in = new DataInputStream(new ByteArrayInputStream(source));
        ByteArrayOutputStream bytes = new ByteArrayOutputStream(source.length + 512);
        DataOutputStream out = new DataOutputStream(bytes);
        if (in.readInt() != 0xCAFEBABE) throw new IOException("Invalid external class header");
        out.writeInt(0xCAFEBABE);
        out.writeShort(in.readUnsignedShort());
        out.writeShort(in.readUnsignedShort());
        int count = in.readUnsignedShort();
        out.writeShort(count);
        for (int i = 1; i < count; i++) {
            int tag = in.readUnsignedByte();
            out.writeByte(tag);
            switch (tag) {
                case 1:
                    out.writeUTF(mapConstant(in.readUTF()));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 11:
                case 12:
                case 17:
                case 18:
                    out.writeInt(in.readInt());
                    break;
                case 5:
                case 6:
                    out.writeLong(in.readLong());
                    i++;
                    break;
                case 7:
                case 8:
                case 16:
                case 19:
                case 20:
                    out.writeShort(in.readUnsignedShort());
                    break;
                case 15:
                    out.writeByte(in.readUnsignedByte());
                    out.writeShort(in.readUnsignedShort());
                    break;
                default:
                    throw new IOException("Unsupported external constant-pool tag " + tag);
            }
        }
        byte[] tail = new byte[in.available()];
        in.readFully(tail);
        out.write(tail);
        return bytes.toByteArray();
    }
}
