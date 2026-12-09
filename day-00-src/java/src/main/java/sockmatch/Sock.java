package sockmatch;

import java.util.Objects;

public record Sock(int size, String color, String material, String pattern, int warmth) {

    public Sock {
        Objects.requireNonNull(color, "color must not be null");
        Objects.requireNonNull(material, "material must not be null");
        Objects.requireNonNull(pattern, "pattern must not be null");
    }

    public boolean hasSamePattern(Sock other) {
        return pattern.equals(other.pattern);
    }

    public boolean hasSameColor(Sock other) {
        return color.equals(other.color);
    }

    public boolean hasSameMaterial(Sock other) {
        return material.equals(other.material);
    }

    public boolean hasSameSize(Sock other) {
        return size == other.size;
    }

    public boolean hasSameWarmth(Sock other) {
        return warmth == other.warmth;
    }

    public boolean seemsIdentical(Sock other) {
        return hasSamePattern(other)
                && hasSameColor(other)
                && hasSameMaterial(other)
                && hasSameSize(other)
                && hasSameWarmth(other);
    }
}