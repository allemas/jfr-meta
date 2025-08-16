package com.allemas.core.asm;

import com.allemas.core.model.Event;
import com.allemas.core.model.Value;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Objects;

import static org.objectweb.asm.Opcodes.*;


/**
 * This class convert allemas.core.Event to ASM final class
 */
public class EventConverter {

    private static final Logger log = LoggerFactory.getLogger(EventConverter.class);

    public static Object convert(Event event, DynamicClassLoader cn) throws InstantiationException, IllegalAccessException {
        String className = event.getName().replace("jdk.", "");
        Object instance = null;
        Class<?> eventClass = null;
        try {
            eventClass = cn.loadClass(className);
        } catch (ClassNotFoundException e) {
            log.warn("Class not found: " + className + " - Creating new class");
            JFRClassWritter writter = new JFRClassWritter(className);
            writter.convertFileds(event);
            eventClass = cn.defineClass(className, writter.generate());

        } finally {

            instance = Objects.requireNonNull(eventClass).newInstance();
            Field[] fields = instance.getClass().getFields();
            for (Field field : fields) {
                try {
                    Field f = eventClass.getField(field.getName());
                    Value v = event.getFields().stream().filter(fieldEvent -> fieldEvent.getName().equals(field.getName())).toList().get(0).getValue();
                    f.set(instance, v.getValue());
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }


        }

        return instance;
    }

}
