package com.bridgelabz.addressbookapp.service;
import com.bridgelabz.addressbookapp.dto.AddressBookDTO;
import com.bridgelabz.addressbookapp.model.AddressBookData;
import org.springframework.stereotype.Service;
import com.bridgelabz.addressbookapp.exceptions.AddressBookNotFoundException;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class AddressBookService implements IAddressBookService {
    private final List<AddressBookData> records = new ArrayList<>();
    private final AtomicInteger nextId = new AtomicInteger(1);

    @Override public synchronized List<AddressBookData> getAll() { return List.copyOf(records); }
    @Override public synchronized AddressBookData getById(int id) {
        return records.stream().filter(item -> item.getId() == id).findFirst()
            .orElseThrow(() -> new AddressBookNotFoundException(id));
    }
    @Override public synchronized AddressBookData create(AddressBookDTO dto) {
        AddressBookData item = new AddressBookData(nextId.getAndIncrement(), dto);
        records.add(item);
        return item;
    }
    @Override public synchronized AddressBookData update(int id, AddressBookDTO dto) {
        AddressBookData current = getById(id);
        current.setName(dto.getName());
        current.setCity(dto.getCity());
        current.setPhone(dto.getPhone());
        return current;
    }
    @Override public synchronized void delete(int id) {
        AddressBookData current = getById(id);
        records.remove(current);
    }
}
