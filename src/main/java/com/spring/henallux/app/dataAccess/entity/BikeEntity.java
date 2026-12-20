package com.spring.henallux.app.dataAccess.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a bike available in the e-store.
 * A bike is identified by a composite key consisting of its reference
 * and the reference of its model. Using {@code @MapsId}
 * It can be associated with a decoration and an order.
 */
@Entity
@Table(name = "bike")
public class BikeEntity {
    @EmbeddedId
    private BikeId id = new BikeId();

    @ManyToOne
    @MapsId("modelRef")
    @JoinColumn(name = "modelref", referencedColumnName = "ref", nullable = false)
    private ModelEntity model;

    @Column(name = "isnew", nullable = false)
    private boolean isNew;

    @Column(name = "isforchildren", nullable = false)
    private boolean isForChildren;

    @Column(name = "isinstock", nullable = false)
    private boolean isInStock;

    @Column(name = "certification", nullable = false, length = 64)
    private String certification;

    @ManyToOne
    @JoinColumns({
            @JoinColumn(name = "pattern", referencedColumnName = "pattern"),
            @JoinColumn(name = "color", referencedColumnName = "color")})
    private DecorationEntity decoration;

    @ManyToOne
    @JoinColumn(name = "orderid")
    private OrderEntity order;

    @OneToMany(mappedBy = "bike")
    private List<BikePieceEntity> pieces = new ArrayList<>();

    public BikeEntity() {}

    public BikeEntity(String ref, ModelEntity model, boolean isNew,
                      boolean isForChildren, boolean isInStock,
                      String certification, DecorationEntity decoration,
                      OrderEntity order) {
        this.id = new BikeId(ref, model.getRef());
        this.model = model;
        this.isNew = isNew;
        this.isForChildren = isForChildren;
        this.isInStock = isInStock;
        this.certification = certification;
        this.decoration = decoration;
        this.order = order;
    }

    public BikeId getId() {
        return id;
    }

    public void setId(BikeId id) {
        this.id = id;
    }
    
    public ModelEntity getModel() {
        return model;
    }

    public void setModel(ModelEntity model) {
        this.model = model;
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

    public void setIsForChildren(boolean isForChildren) {
        this.isForChildren = isForChildren;
    }

    public boolean getIsInStock() {
        return isInStock;
    }

    public void setIsInStock(boolean isInStock) {
        this.isInStock = isInStock;
    }
    public String getCertification() {
        return certification;
    }

    public void setCertification(String certification) {
        this.certification = certification;
    }

    public DecorationEntity getDecoration() {
        return decoration;
    }

    public void setDecoration(DecorationEntity decoration) {
        this.decoration = decoration;
    }

    public OrderEntity getOrder() {
        return order;
    }

    public void setOrder(OrderEntity order) {
        this.order = order;
    }

    public List<BikePieceEntity> getPieces() {
        return pieces;
    }

    public void setPieces(List<BikePieceEntity> pieces) {
        this.pieces = pieces;
    }
}
