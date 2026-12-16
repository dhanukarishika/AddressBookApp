package com.bridgelabz.addressbookapp.service;
import com.bridgelabz.addressbookapp.dto.AddressBookDTO;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;
import static org.junit.jupiter.api.Assertions.*;
class AddressBookServiceTest {
    private final AddressBookService service = new AddressBookService();
    @Test void fullCrudLifecycle() {
        AddressBookDTO input = new AddressBookDTO("Lisa", "Mumbai", "9876543210");
        int id = service.create(input).getId();
        assertEquals(1, service.getAll().size());
        assertEquals("Lisa", service.getById(id).getName());
        service.update(id, new AddressBookDTO("Anna", "Delhi", "9876543211"));
        assertEquals("Anna", service.getById(id).getName());
        service.delete(id);
        assertTrue(service.getAll().isEmpty());
        assertThrows(ResponseStatusException.class, () -> service.getById(id));
    }
    @Test void missingIdCannotBeUpdatedOrDeleted() {
        assertThrows(ResponseStatusException.class, () -> service.update(999, new AddressBookDTO("Lisa", "Mumbai", "9876543210")));
        assertThrows(ResponseStatusException.class, () -> service.delete(999));
    }
}
