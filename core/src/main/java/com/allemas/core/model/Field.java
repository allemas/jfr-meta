package com.allemas.core.model;


import jdk.jfr.ValueDescriptor;
import jdk.jfr.consumer.RecordedEvent;

import java.util.Objects;

public class Field {

    private final String contentType;
    private final Value value;
    private final String name;


    public Field(String contentType, Value type, String name) {
        this.contentType = contentType;
        this.value = Objects.requireNonNull(type);
        this.name = Objects.requireNonNull(name, "Name of value descriptor can't be null");
    }

    public static Field transform(ValueDescriptor field, RecordedEvent recordedEvent) {
        String fieldName = field.getName();
        String contentType = field.getContentType();
        Type type = Type.fromTypeName(field.getTypeName().toUpperCase());

        Object jfrValue = recordedEvent.getValue(fieldName);
        Value<?> value = new Value<>(jfrValue, type);
        return new Field(contentType, value, fieldName);
    }


    public String getContentType() {
        return contentType;
    }

    public Value getValue() {
        return value;
    }

    public String getName() {
        return name;
    }


    @Override
    public String toString() {
        return "Field{" +
                "contentType='" + contentType + '\'' +
                ", value=" + value +
                ", name='" + name + '\'' +
                '}';
    }
}
