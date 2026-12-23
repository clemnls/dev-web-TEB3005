package com.spring.henallux.app.dataAccess.util;

import com.spring.henallux.app.dataAccess.entity.InvoiceEntity;
import com.spring.henallux.app.model.Invoice;

public interface InvoiceMapper {

    Invoice invoiceEntityToInvoice(InvoiceEntity entity);

    InvoiceEntity invoiceToInvoiceEntity(Invoice invoice);
}
