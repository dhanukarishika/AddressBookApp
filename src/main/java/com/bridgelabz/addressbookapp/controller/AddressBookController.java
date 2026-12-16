package com.bridgelabz.addressbookapp.controller;
import com.bridgelabz.addressbookapp.dto.AddressBookDTO;
import com.bridgelabz.addressbookapp.dto.ResponseDTO;
import com.bridgelabz.addressbookapp.model.AddressBookData;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/addressbookservice")
public class AddressBookController {
    @GetMapping({"", "/"}) public ResponseEntity<ResponseDTO> all() { return ResponseEntity.ok(new ResponseDTO("No records yet", List.of())); }
    @GetMapping("/get/{id}") public ResponseEntity<ResponseDTO> byId(@PathVariable int id) { return ResponseEntity.ok(new ResponseDTO("Example", new AddressBookData(id, new AddressBookDTO("Lisa", "Mumbai", "9876543210")))); }
    @PostMapping("/create") public ResponseEntity<ResponseDTO> create(@Valid @RequestBody AddressBookDTO input) { return ResponseEntity.status(201).body(new ResponseDTO("Created example", new AddressBookData(1, input))); }
    @PutMapping("/update/{id}") public ResponseEntity<ResponseDTO> update(@PathVariable int id, @Valid @RequestBody AddressBookDTO input) { return ResponseEntity.ok(new ResponseDTO("Updated example", new AddressBookData(id, input))); }
    @DeleteMapping("/delete/{id}") public ResponseEntity<ResponseDTO> delete(@PathVariable int id) { return ResponseEntity.ok(new ResponseDTO("Deleted example", id)); }
}
