package com.bridgelabz.addressbookapp.model;
import com.bridgelabz.addressbookapp.dto.AddressBookDTO;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class AddressBookDataTest {
    @Test void mapsDtoAndId() {
        AddressBookData item = new AddressBookData(1, new AddressBookDTO("Lisa", "Mumbai", "9876543210"));
        assertEquals(1, item.getId());
        assertEquals("Lisa", item.getName());
    }
}
