package com.allemas.core.model;

import java.util.ArrayList;
import java.util.List;

public class Event {

    private final String name;

    private final List<Field> fields;

    public Event(String name) {
        this.name = name;
        this.fields = new ArrayList<>();
    }

    public void addField(Field field) {
        fields.add(field);
    }

    public String getName() {
        return name;
    }

    public List<Field> getFields() {
        return fields;
    }

    @Override
    public String toString() {
        return "Event [name=" + name + ", fields=" + fields + "]";
    }
}
