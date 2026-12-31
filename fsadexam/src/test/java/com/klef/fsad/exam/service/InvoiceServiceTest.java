package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Invoice;
import com.klef.fsad.exam.repository.InvoiceRepository;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class InvoiceServiceTest {
    private final InvoiceRepository repo = mock(InvoiceRepository.class);
    private final InvoiceService service = new InvoiceService(repo);

    @Test
    void returnsThePersistedRecord() {
        var input = new Invoice();
        var persisted = new Invoice();
        when(repo.save(input)).thenReturn(persisted);
        assertSame(persisted, service.addInvoice(input));
        verify(repo).save(input);
    }

    @Test
    void returnsTheInvoicesInRepositoryOrder() {
        var records = java.util.List.of(new Invoice(), new Invoice());
        when(repo.findAll()).thenReturn(records);
        assertEquals(records, service.getAllInvoices());
    }
}
