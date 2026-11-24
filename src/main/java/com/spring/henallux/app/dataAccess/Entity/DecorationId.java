package com.spring.henallux.app.dataAccess.Entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class DecorationId implements Serializable {
    @Column(name = "pattern", length = 64)
    private String pattern;

    @Column(name = "color", length = 64)
    private String color;

    public DecorationId() {}

    public DecorationId(String pattern, String color) {
        this.pattern = pattern;
        this.color = color;
    }

    public String getPattern() { return pattern; }
    public String getColor() { return color; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof DecorationId that)) return false;
        return Objects.equals(pattern, that.pattern) && Objects.equals(color, that.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(pattern, color);
    }
}
