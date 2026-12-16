package com.bridgelabz.addressbookapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/addressbookservice")
public class AddressBookController {

    @GetMapping("/")
    public ResponseEntity<?> getContacts() {
        return ResponseEntity.ok(
                Map.of("message", "GET Address Book contacts"));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getContact(@PathVariable int id) {
        return ResponseEntity.ok(
                Map.of("message", "GET contact", "id", id));
    }

    @PostMapping("/create")
    public ResponseEntity<?> createContact(
            @RequestBody Map<String, Object> contact) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("message", "Contact received",
                             "data", contact));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateContact(
            @PathVariable int id,
            @RequestBody Map<String, Object> contact) {
        return ResponseEntity.ok(
                Map.of("message", "Update request received",
                       "id", id, "data", contact));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteContact(@PathVariable int id) {
        return ResponseEntity.ok(
                Map.of("message", "Delete request received",
                       "id", id));
    }
}
