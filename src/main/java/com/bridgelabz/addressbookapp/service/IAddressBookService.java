package com.bridgelabz.addressbookapp.service;
import com.bridgelabz.addressbookapp.dto.AddressBookDTO;
import com.bridgelabz.addressbookapp.model.AddressBookData;
import java.util.List;
public interface IAddressBookService {
    List<AddressBookData> getAll();
    AddressBookData getById(int id);
    AddressBookData create(AddressBookDTO dto);
    AddressBookData update(int id, AddressBookDTO dto);
    void delete(int id);
}
