
package com.spring.henallux.app.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a bike model available in the eshop.
 * A model describes the characteristics of a type of bike,
 * While a {@link Bike} represents a specific product available for sale,
 */
public class Model {
    private String ref;
    private String name;
    private String brand;
    private String type;
    private boolean isForChildren;
    private BigDecimal price;
    private Integer size;
    private BigDecimal weight;
    private List<PieceQuantity> pieces;

    public Model(String ref, String name, String brand, String type,
                 boolean isForChildren, BigDecimal price,
                 Integer size, BigDecimal weight) {
        setRef(ref);
        setName(name);
        setBrand(brand);
        setType(type);
        setForChildren(isForChildren);
        setPrice(price);
        setSize(size);
        setWeight(weight);
        pieces = new ArrayList<>();
    }

    public String getRef() {
        return ref;
    }

    public void setRef(String ref) {
        if (ref == null || ref.trim().isEmpty()) {
            throw new IllegalArgumentException("invalid ref");
        }
        this.ref = ref;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("invalid name");
        }
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        if (brand == null || brand.trim().isEmpty()) {
            throw new IllegalArgumentException("invalid brand");
        }
        this.brand = brand;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("invalid type");
        }
        this.type = type;
    }

    public boolean isForChildren() {
        return isForChildren;
    }

    public void setForChildren(boolean forChildren) {
        this.isForChildren = forChildren;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("invalid price");
        }
        this.price = price;
    }

    public Integer getSize() {
        return size;
    }

    public void setSize(Integer size) {
        if (size == null || size <= 0) {
            throw new IllegalArgumentException("invalid size");
        }
        this.size = size;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public void setWeight(BigDecimal weight) {
        if (weight == null || weight.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("invalid weight");
        }
        this.weight = weight;
    }

    public List<PieceQuantity> getPieces() {
        return pieces;
    }

    public void setPieces(List<PieceQuantity> pieces) {
        this.pieces = pieces;
    }

    @Override
    public String toString() {
        return "Model{" +
                "ref=" + ref +
                ", name=" + name +
                ", brand=" + brand +
                ", type=" + type +
                ", isForChildren=" + isForChildren +
                ", price=" + price +
                ", size=" + size +
                ", weight=" + weight +
                ", piecesCount=" + (pieces != null ? pieces.size() : 0) + '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Model)) return false;

        Model model = (Model) obj;
        return Objects.equals(ref, model.ref);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ref);
    }
}
