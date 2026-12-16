package com.bridgelabz.addressbookapp.controller;

import com.bridgelabz.addressbookapp.dto.AddressBookDTO;
import com.bridgelabz.addressbookapp.dto.ResponseDTO;
import com.bridgelabz.addressbookapp.model.AddressBookData;
import com.bridgelabz.addressbookapp.service.IAddressBookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/addressbookservice")
public class AddressBookController {
    private final IAddressBookService service;
    @Autowired
    public AddressBookController(IAddressBookService service) { this.service = service; }

    @GetMapping({"", "/"})
    public ResponseEntity<ResponseDTO> getAll() {
        return ResponseEntity.ok(new ResponseDTO("Found records", service.getAll()));
    }
    @GetMapping("/get/{id}")
    public ResponseEntity<ResponseDTO> getById(@PathVariable int id) {
        return ResponseEntity.ok(new ResponseDTO("Record found", service.getById(id)));
    }
    @PostMapping("/create")
    public ResponseEntity<ResponseDTO> create(@Valid @RequestBody AddressBookDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseDTO("Record created", service.create(dto)));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseDTO> update(@PathVariable int id, @Valid @RequestBody AddressBookDTO dto) {
        return ResponseEntity.ok(new ResponseDTO("Record updated", service.update(id, dto)));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseDTO> delete(@PathVariable int id) {
        service.delete(id);
        return ResponseEntity.ok(new ResponseDTO("Record deleted", id));
    }
}
