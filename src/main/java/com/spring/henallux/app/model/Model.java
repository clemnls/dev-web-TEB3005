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
    private boolean isForChildren;
    private BigDecimal price;
    private Integer size;
    private BigDecimal weight;
    private List<PieceQuantity> pieces;

    public Model(String ref, boolean isForChildren,
                 BigDecimal price, Integer size, BigDecimal weight) throws Exception {
        setRef(ref);
        setForChildren(isForChildren);
        setPrice(price);
        setSize(size);
        setWeight(weight);
        pieces = new ArrayList<>();
    }

    public String getRef() {
        return ref;
    }

    public void setRef(String ref) throws Exception {
        if (ref == null || ref.trim().isEmpty()) {
            throw new Exception("invalid ref");
        }
        this.ref = ref;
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

    public void setPrice(BigDecimal price) throws Exception {
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new Exception("invalid price");
        }
        this.price = price;
    }

    public Integer getSize() {
        return size;
    }

    public void setSize(Integer size) throws Exception {
        if (size == null || size <= 0) {
            throw new Exception("invalid size");
        }
        this.size = size;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public void setWeight(BigDecimal weight) throws Exception {
        if (weight == null || weight.compareTo(BigDecimal.ZERO) < 0) {
            throw new Exception("invalid weight");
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
