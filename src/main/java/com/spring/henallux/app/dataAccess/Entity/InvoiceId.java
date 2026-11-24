package com.spring.henallux.app.dataAccess.Entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class InvoiceId implements Serializable {
    @Column(name = "clientEmail", length = 255)
    private String clientEmail;

    @Column(name = "refInvoice")
    private Integer refInvoice;

    public InvoiceId() {}

    public InvoiceId(String clientEmail, Integer refInvoice) {
        this.clientEmail = clientEmail;
        this.refInvoice = refInvoice;
    }

    public String getClientEmail() { return clientEmail; }
    public Integer getRefInvoice() { return refInvoice; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof InvoiceId that)) return false;
        return Objects.equals(clientEmail, that.clientEmail)
                && Objects.equals(refInvoice, that.refInvoice);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clientEmail, refInvoice);
    }
}