package com.allemas.core.model;

public class Value<T> {

    private final T value;
    private final Type type;

    public Value(T value, Type type) {
        this.value = value;
        this.type = type;
    }


    public T getValue() {
        return value;
    }

    public Type getType() {
        return type;
    }


    @Override
    public String toString() {
        return "Value{" +
                "  value=" + value +
                ", valueTypeName=" + value.getClass().getTypeName() +
                ", type=" + type +
                '}';
    }
}
