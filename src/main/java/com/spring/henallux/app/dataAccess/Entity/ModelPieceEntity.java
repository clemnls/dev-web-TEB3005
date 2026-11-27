package com.spring.henallux.app.dataAccess.entity;

import jakarta.persistence.*;

/**
 * Represents the association between a bicycle model and a piece.
 * Stores the quantity of each piece required for a particular model.
 * Uses {@code @MapsId} to map both foreign keys to the composite primary key.
 */
@Entity
@Table(name = "modelpiece")
public class ModelPieceEntity {
    @EmbeddedId
    private ModelPieceId id = new ModelPieceId();

    @ManyToOne
    @MapsId("modelRef")
    @JoinColumn(name = "modelRef", nullable = false)
    private ModelEntity model;

    @ManyToOne
    @MapsId("pieceRef")
    @JoinColumn(name = "pieceRef", nullable = false)
    private PieceEntity piece;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    public ModelPieceEntity() {
    }

    public ModelPieceEntity(ModelEntity model, PieceEntity piece, Integer quantity) {
        this.model = model;
        this.piece = piece;
        this.quantity = quantity;
        this.id = new ModelPieceId(model.getRef(), piece.getRef());
    }

    public ModelPieceId getId() {
        return id;
    }

    public void setId(ModelPieceId id) {
        this.id = id;
    }

    public ModelEntity getModel() {
        return model;
    }

    public void setModel(ModelEntity model) {
        this.model = model;
    }

    public PieceEntity getPiece() {
        return piece;
    }

    public void setPiece(PieceEntity piece) {
        this.piece = piece;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}