package com.allemas.core.asm;

import com.allemas.core.model.Event;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.FieldNode;

import static org.objectweb.asm.Opcodes.*;

public class JFRClassWritter extends ClassWriter {

    public JFRClassWritter(String nameClass) {
        super(0);
        visit(V1_8, ACC_PUBLIC, nameClass, null, "com/allemas/core/asm/BaseEventClass", null);

        MethodVisitor mv = this.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
        mv.visitVarInsn(ALOAD, 0);
        mv.visitMethodInsn(INVOKESPECIAL,
                "com/allemas/core/asm/BaseEventClass",
                "<init>",
                "()V");
        mv.visitInsn(RETURN);
        mv.visitMaxs(1, 1);
        mv.visitEnd();
        visitEnd();
    }

    public void convertFileds(Event event) {
        event.getFields().forEach(field -> {
            visitField(ACC_PUBLIC, field.getName(), toDescriptor(field.getValue().getType()), "", field.getValue().getValue());
            visitEnd();
        });
    }

    public byte[] generate() {
        return this.toByteArray();
    }


    static String toDescriptor(com.allemas.core.model.Type type) {
        return switch (type) {
            case DOUBLE -> "D";
            case FLOAT -> "F";
            case INTEGER -> "I";
            case LONG -> "J";
            case SHORT -> "S";
            case BOOLEAN -> "Z";
            case THREAD -> Type.getDescriptor(Thread.class);
            case INT -> Type.getDescriptor(Integer.class);
            case STRING -> Type.getDescriptor(String.class);
            case OBJECT -> Type.getDescriptor(Object.class);
            case DATE, DATETIME, TIME, TIMESTAMP -> Type.getDescriptor(java.util.Date.class);
        };
    }
}
