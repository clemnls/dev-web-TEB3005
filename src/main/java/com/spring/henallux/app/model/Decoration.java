package com.spring.henallux.app.model;

import java.util.Objects;

/**
 * Represents a bike decoration defined by a {@code pattern} and a {@code color}.
 * Both values must be provided together, or both be null due to a composite primary key
 * in the database.
 * Used by {@link Bike} to define its visual appearance.
 */
public class Decoration {
    private String pattern;
    private String color;

    public Decoration(String pattern, String color) throws Exception {
        setDecoration(pattern, color);
    }

    public void setDecoration(String pattern, String color) throws Exception {
        if ((pattern == null) == (color == null)) {
            this.pattern = pattern;
            this.color = color;
        } else {
            throw new Exception("pattern and color must be both set or both null");
        }
    }

    public String getPattern() {
        return pattern;
    }

    public String getColor() {
        return color;
    }

    @Override
    public String toString() {
        return "Decoration{" +
                "pattern=" + pattern +
                ", color=" + color + '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Decoration)) return false;

        Decoration decoration = (Decoration) obj;
        return Objects.equals(pattern, decoration.pattern)
                && Objects.equals(color, decoration.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(pattern, color);
    }
}
