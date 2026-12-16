package com.bridgelabz.addressbookapp.controller;

import com.bridgelabz.addressbookapp.dto.AddressBookDTO;
import com.bridgelabz.addressbookapp.model.AddressBookData;
import com.bridgelabz.addressbookapp.service.IAddressBookService;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class AddressBookMockitoTest {

    @Test
    void controllerDelegatesCreationToService() {
        IAddressBookService service = mock(IAddressBookService.class);
        AddressBookController controller = new AddressBookController(service);

        AddressBookDTO dto =
                new AddressBookDTO("Rishika", "Ranchi", "9876543210");

        AddressBookData data = new AddressBookData(1, dto);

        when(service.create(dto)).thenReturn(data);

        var response = controller.create(dto);

        assertEquals(201, response.getStatusCode().value());
        assertSame(data, response.getBody().getData());

        verify(service).create(dto);
    }
}
