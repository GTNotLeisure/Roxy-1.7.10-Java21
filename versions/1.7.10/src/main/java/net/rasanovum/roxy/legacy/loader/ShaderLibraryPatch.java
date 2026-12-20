package net.rasanovum.roxy.legacy.loader;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

public class ShaderLibraryPatch {

    private static final String REVERSE_DEPTH = "stupidEvilHackFixForRevZThatReallyShouldntExistOrBeDoneEverNeedsFixing";

    private ShaderLibraryPatch() {}

    public static byte[] apply(String name, byte[] input) {
        if (!name.equals("me.cortex.voxy.client.iris.IrisShaderPatch")) return input;
        ClassNode type = new ClassNode(Opcodes.ASM9);
        new ClassReader(input).accept(type, 0);
        // ModelInputPatch selects conventional OpenGL depth. Preserve both pack fragments in that convention.
        // The unused transformer and its lambda also reference parser types exclusive to modern Iris.
        type.methods.removeIf(
            method -> method.name.equals(REVERSE_DEPTH) || method.name.equals("lambda$" + REVERSE_DEPTH + "$0"));
        for (MethodNode method : type.methods) for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (instruction instanceof FieldInsnNode) {
                FieldInsnNode field = (FieldInsnNode) instruction;
                if (field.owner.equals("com/google/gson/Strictness") && field.name.equals("LENIENT"))
                    method.instructions.remove(field);
            } else if (instruction instanceof MethodInsnNode) {
                MethodInsnNode call = (MethodInsnNode) instruction;
                if (call.getOpcode() == Opcodes.INVOKESTATIC && call.owner.equals(type.name)
                    && call.name.equals(REVERSE_DEPTH)
                    && call.desc.equals("(Ljava/lang/String;)Ljava/lang/String;")) {
                    method.instructions.remove(call);
                } else if (call.owner.equals("com/google/gson/GsonBuilder") && call.name.equals("setStrictness")) {
                    call.name = "setLenient";
                    call.desc = "()Lcom/google/gson/GsonBuilder;";
                }
            }
        }
        ClassWriter writer = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        type.accept(writer);
        return writer.toByteArray();
    }
}
