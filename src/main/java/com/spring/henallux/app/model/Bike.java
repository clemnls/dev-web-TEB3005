package com.spring.henallux.app.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a bike that can be sold in the eshop.
 * It implements {@link Product} to be handled like an accessory when adding products
 * to a {@link Cart} or creating an {@link OrderLine}.
 */
public class Bike implements Product {
    private String ref;
    private Model modelRef;
    private BigDecimal price;
    private boolean isNew;
    private boolean isForChildren;
    private boolean isInStock;
    private String certification;
    private Decoration decoration;
    private List<PieceQuantity> pieces;

    public Bike(String ref, Model modelRef, BigDecimal price, boolean isNew, boolean isForChildren, boolean isInStock, String certification) throws Exception {
        setRef(ref);
        setModelRef(modelRef);
        setPrice(price);
        setIsNew(isNew);
        setIsForChildren(isForChildren);
        setIsInStock(isInStock);
        setCertification(certification);
        pieces = new ArrayList<>();
    }

    public String getRef() {
        return ref;
    }

    public void setRef(String ref) throws Exception {
        if (ref == null || ref.trim().isEmpty()) {
            throw new Exception("invalide ref");
        }
        this.ref = ref;
    }

    public Model getModelRef() {
        return modelRef;
    }

    public void setModelRef(Model modelRef) throws Exception {
        if (modelRef == null) {
            throw new Exception("Model can not be null");
        }
        this.modelRef = modelRef;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) throws Exception {
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new Exception("Prix invalide");
        }
        this.price = price;
    }

    public boolean getIsNew() {
        return isNew;
    }

    public void setIsNew(boolean isNew) {
        this.isNew = isNew;
    }

    public boolean getIsForChildren() {
        return isForChildren;
    }

    public void setIsForChildren(boolean forChildren) {
        this.isForChildren = forChildren;
    }

    public boolean getIsInStock() {
        return isInStock;
    }

    public void setIsInStock(boolean inStock) {
        this.isInStock = inStock;
    }

    public String getCertification() {
        return certification;
    }

    public void setCertification(String certification) {
        this.certification = certification;
    }

    public void setDecoration(String pattern, String color) throws Exception {
        if (pattern != null && color != null){
            this.decoration = new Decoration(pattern, color);
        }
    }

    public void setDecoration(Decoration decoration) {
        this.decoration = decoration;
    }

    public Decoration getDecoration() {
        return decoration;
    }

    public List<PieceQuantity> getPieces() {
        return pieces;
    }

    public void setPieces(List<PieceQuantity> pieces) throws Exception {
        if (pieces == null) throw new Exception("Pieces can not be null");
        this.pieces = pieces;
    }

    public String getLabel() {
        return "Bike " + modelRef.getRef() + " (" + ref + ")";
    }

    @Override
    public String toString() {
        return "Bike{" +
                "ref=" + ref +
                ", modelRef=" + (modelRef != null ? modelRef.getRef() : null) +
                ", price=" + price +
                ", isNew=" + isNew +
                ", isForChildren=" + isForChildren +
                ", isInStock=" + isInStock +
                ", certification=" + certification +
                ", decoration=" + decoration +
                ", piecesCount=" + (pieces != null ? pieces.size() : 0) +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Bike)) return false;

        Bike bike = (Bike) obj;
        return Objects.equals(ref, bike.ref)
                && Objects.equals(
                modelRef != null ? modelRef.getRef() : null,
                bike.modelRef != null ? bike.modelRef.getRef() : null
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(ref, modelRef != null ? modelRef.getRef() : null);
    }
}
