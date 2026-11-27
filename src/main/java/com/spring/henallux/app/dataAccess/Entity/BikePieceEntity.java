package com.spring.henallux.app.dataAccess.entity;

import jakarta.persistence.*;

/**
 * Represents the association between a bike and one of its pieces.
 * Stores the quantity of the piece used on a bike.
 * Uses {@code @MapsId} to map the piece reference to the composite primary key.
 */
@Entity
@Table(name = "bikePiece")
public class BikePieceEntity {
    @EmbeddedId
    private BikePieceId id = new BikePieceId();

    @ManyToOne
    @MapsId("pieceRef")
    @JoinColumn(name = "pieceRef", nullable = false)
    private PieceEntity piece;

    @Column(name = "quantity", nullable = false)
    private Integer quantity = 1;

    public BikePieceEntity() {
    }

    public BikePieceEntity(String bikeRef, String modelRef, PieceEntity piece, Integer quantity) {
        this.id = new BikePieceId(bikeRef, modelRef, piece.getRef());
        this.piece = piece;
        this.quantity = quantity;
    }

    public BikePieceId getId() {
        return id;
    }

    public void setId(BikePieceId id) {
        this.id = id;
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