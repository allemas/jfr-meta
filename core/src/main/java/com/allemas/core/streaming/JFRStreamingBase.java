package com.allemas.core.streaming;

import com.allemas.core.JFRMetaConsumer;
import com.allemas.core.asm.DynamicClassLoader;
import jdk.jfr.consumer.RecordedEvent;
import jdk.jfr.consumer.RecordingStream;

import java.lang.reflect.InvocationTargetException;
import java.time.Duration;
import java.util.List;
import java.util.function.Consumer;

import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.objectweb.asm.Opcodes.ACC_PUBLIC;
import static org.objectweb.asm.Opcodes.V1_8;

public class JFRStreamingBase {
    private static final Logger logger = LoggerFactory.getLogger(JFRStreamingBase.class);


    private final List<String> events = List.of(
            "jdk.CPULoad",
            "jdk.ThreadSleep",
            "jdk.GarbageCollection",
            //"jdk.JavaMonitorEnter",
            //"jdk.ExceptionThrow",
            //"jdk.SocketRead",
            "jdk.ClassLoading"
    );

    private final JFRMetaConsumer jfrMetaConsumer = new JFRMetaConsumer();

    public void stream(Consumer<RecordedEvent> onEvent) {
        DynamicClassLoader cn = new DynamicClassLoader();
        try {
            RecordingStream rs = new RecordingStream();
            for (String eventName : events) {
                rs.enable(eventName).withPeriod(Duration.ofSeconds(1));
            }
            rs.onEvent(jfrMetaConsumer.consume());
            rs.startAsync();
            logger.info("JFR Streaming started");
        } catch (Exception e) {
            logger.error(e.getMessage());
        }
    }


    public static Consumer<RecordedEvent> getConsumerEventBase() {
        return (recordedEvent -> {
            recordedEvent.getFields().forEach(field -> {
                String name = field.getName();
                Object value = recordedEvent.getValue(name);
            });
        });

    }

}
