package com.allemas.core.model;

import java.util.Arrays;


public enum Type {
    DOUBLE(double.class),
    FLOAT(float.class),
    INTEGER(Integer.class),
    INT(int.class),
    LONG(long.class),
    SHORT(short.class),
    STRING(String.class),
    BOOLEAN(Boolean.class),
    DATE(java.util.Date.class),
    DATETIME(java.time.LocalDateTime.class),
    TIME(java.time.LocalTime.class),
    TIMESTAMP(java.time.Instant.class),
    OBJECT(Object.class),
    THREAD(Thread.class);


    private final Class<?> clazz;

    Type(Class<?> clazz) {
        this.clazz = clazz;
    }

    public Class<?> getClazz() {
        return clazz;
    }

    public static Type fromClass(Class<?> c) {
        return Arrays.stream(values())
                .filter(t -> t.clazz.equals(c))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No Type for class: " + c));
    }

    public static Type fromTypeName(String typeName) {
        String simple = typeName.contains(".") ?
                typeName.substring(typeName.lastIndexOf('.') + 1).toUpperCase() :
                typeName.toUpperCase();
        return Arrays.stream(values())
                .filter(t -> t.name().equals(simple))
                .findFirst()
                .orElse(OBJECT);
    }
}


