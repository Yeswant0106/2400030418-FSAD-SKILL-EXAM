package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Invoice;
import com.klef.fsad.exam.repository.InvoiceRepository;

@Service
public class InvoiceService 
{
    private final InvoiceRepository invoiceRepository;

    public InvoiceService(InvoiceRepository invoiceRepository) {
        this.invoiceRepository = invoiceRepository;
    }

    public Invoice addInvoice(Invoice invoice)
    {
        return invoiceRepository.save(invoice);
    }

    public List<Invoice> getAllInvoices()
    {
        return invoiceRepository.findAll();
    }
}
