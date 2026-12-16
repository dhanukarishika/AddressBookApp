package com.bridgelabz.addressbookapp.dto;
import org.junit.jupiter.api.Test;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import static org.junit.jupiter.api.Assertions.*;
class AddressBookDTOTest {
    private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();
    @Test void acceptsValidData() {
        AddressBookDTO dto = new AddressBookDTO("Lisa", "Mumbai", "9876543210");
        assertTrue(validator.validate(dto).isEmpty());
    }
    @Test void rejectsInvalidData() {
        AddressBookDTO dto = new AddressBookDTO("", "", "");
        assertFalse(validator.validate(dto).isEmpty());
    }
}
