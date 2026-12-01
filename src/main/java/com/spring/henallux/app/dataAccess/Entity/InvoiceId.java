package com.spring.henallux.app.dataAccess.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * Represents the composite primary key of {@link InvoiceEntity} (refInvoice, refInvoice).
 * Consists of the client's email address and the invoice reference.
 * Implements {@code equals()} and {@code hashCode()} to ensure a correct comparison of composite keys.
 * Required because JPA needs a single object to represent a multi-column key.
 */
@Embeddable
public class InvoiceId implements Serializable {
    @Column(name = "clientemail", length = 255)
    private String clientEmail;

    @Column(name = "refinvoice")
    private Integer refInvoice;

    public InvoiceId() {}

    public InvoiceId(String clientEmail, Integer refInvoice) {
        this.clientEmail = clientEmail;
        this.refInvoice = refInvoice;
    }

    public String getClientEmail() { return clientEmail; }
    public Integer getRefInvoice() { return refInvoice; }

    /**
     * Checks whether two obj contain the same {@code client email} and {@code invoice reference}.
     * @param obj the object to compare with
     * @return true if both IDs contain the same values, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof InvoiceId that)) return false;
        return Objects.equals(clientEmail, that.clientEmail)
                && Objects.equals(refInvoice, that.refInvoice);
    }

    /**
     * Generates a hash code based on the {@code client email} and {@code invoice reference}.
     * @return the hash code of this composite ID
     */
    @Override
    public int hashCode() {
        return Objects.hash(clientEmail, refInvoice);
    }
}