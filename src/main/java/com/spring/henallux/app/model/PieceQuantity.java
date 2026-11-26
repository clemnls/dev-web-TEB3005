package com.spring.henallux.app.model;

/**
 * A piece used by a bike with the quantity needed (ex 2 wheels).
 */
public class PieceQuantity {
    private Piece piece;
    private int quantity;

    public PieceQuantity(Piece piece, int quantity) throws Exception {
        setPiece(piece);
        setQuantity(quantity);
    }

    public Piece getPiece() {
        return piece;
    }

    public void setPiece(Piece piece) throws Exception {
        if (piece == null) throw new Exception("Piece can not be null");
        this.piece = piece;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) throws Exception {
        if (quantity <= 0) throw new Exception("invalid quantity");
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "PieceQuantity{" +
                "piece=" + (piece != null ? piece.getRef() : null) +
                ", quantity=" + quantity + '}';
    }
}