package com.bridgelabz.addressbookapp.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class AddressBookNotFoundException extends ResponseStatusException {

    public AddressBookNotFoundException(int id) {
        super(HttpStatus.NOT_FOUND, "Contact not found with ID: " + id);
    }
}
