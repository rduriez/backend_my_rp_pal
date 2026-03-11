package com.my_rp_pal.backend_my_rp_pal.service;

import com.my_rp_pal.backend_my_rp_pal.model.Item;
import com.my_rp_pal.backend_my_rp_pal.repository.ItemRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Data
@Service
public class ItemService {

    @Autowired
    private ItemRepository itemRepository;

    public Iterable<Item> getItems() {
        return itemRepository.findAll();
    }

    public Optional<Item> getItem(final Long id) {
        return itemRepository.findById(id);
    }

    public Item saveItem(Item item) {
        return itemRepository.save(item);
    }

    public void deleteItem(final Long id) {
        itemRepository.deleteById(id);
    }
}