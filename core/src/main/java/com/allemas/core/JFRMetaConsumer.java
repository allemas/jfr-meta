package com.allemas.core;

import com.allemas.core.asm.DynamicClassLoader;
import com.allemas.core.asm.EventConverter;
import com.allemas.core.model.Event;
import com.allemas.core.model.Field;
import jdk.jfr.consumer.RecordedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Objects;
import java.util.function.Consumer;

public class JFRMetaConsumer {

    private final Logger logger = LoggerFactory.getLogger(JFRMetaConsumer.class);
    private DynamicClassLoader cs = new DynamicClassLoader();


    public Consumer<RecordedEvent> consume() {
        return (recordedEvent -> {
            Event event = new Event(recordedEvent.getEventType().getName());
            recordedEvent.getFields().forEach(field -> {
                Field transform = Field.transform(field, recordedEvent);
                if (transform != null)
                    event.addField(transform);
            });

            try {
                logger.info(EventConverter.convert(event, cs).toString());
            } catch (InstantiationException e) {
                throw new RuntimeException(e);
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }

//            logger.debug(event.toString());
        });
    }

}
