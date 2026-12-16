package com.bridgelabz.addressbookapp.service;

import com.bridgelabz.addressbookapp.dto.AddressBookDTO;
import com.bridgelabz.addressbookapp.model.AddressBookData;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AddressBookService implements IAddressBookService {

    @Override
    public List<AddressBookData> getAll() {
        return List.of();
    }

    @Override
    public AddressBookData getById(int id) {
        return new AddressBookData(id,
                new AddressBookDTO("Lisa", "Mumbai", "9876543210"));
    }

    @Override
    public AddressBookData create(AddressBookDTO dto) {
        return new AddressBookData(1, dto);
    }

    @Override
    public AddressBookData update(int id, AddressBookDTO dto) {
        return new AddressBookData(id, dto);
    }

    @Override
    public void delete(int id) {
        // Storage and deletion will be implemented in UC5.
    }
}
