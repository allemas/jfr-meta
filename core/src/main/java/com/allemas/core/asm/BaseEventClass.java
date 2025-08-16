package com.allemas.core.asm;

import java.lang.reflect.Field;

public class BaseEventClass {
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(getClass().getSimpleName()).append(" { ");
        for (Field f : getClass().getDeclaredFields()) {
            f.setAccessible(true);
            try {
                sb.append(f.getName()).append("=").append(f.get(this)).append(", ");
            } catch (Exception ignored) {
            }
        }
        if (sb.lastIndexOf(", ") == sb.length() - 2) {
            sb.setLength(sb.length() - 2);
        }
        return sb.append(" }").toString();
    }
}
