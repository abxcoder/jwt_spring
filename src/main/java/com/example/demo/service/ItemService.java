package com.example.demo.service;

import com.example.demo.dto.ItemRequest;
import com.example.demo.dto.ItemResponse;
import com.example.demo.entity.Item;
import com.example.demo.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ItemService {

    private final ItemRepository itemRepository;

    @Transactional(readOnly = true)
    public List<ItemResponse> getAllItems() {
        return itemRepository.findAll().stream()
                .map(ItemResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ItemResponse getItemById(Long id) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Barang tidak ditemukan dengan ID: " + id));
        return ItemResponse.fromEntity(item);
    }

    @Transactional
    public ItemResponse createItem(ItemRequest request) {
        if (itemRepository.existsByKodeBarang(request.getKodeBarang())) {
            throw new RuntimeException("Kode barang sudah ada: " + request.getKodeBarang());
        }

        Item item = Item.builder()
                .kodeBarang(request.getKodeBarang())
                .namaBarang(request.getNamaBarang())
                .stok(request.getStok())
                .satuan(request.getSatuan())
                .build();

        item = itemRepository.save(item);
        return ItemResponse.fromEntity(item);
    }

    @Transactional
    public ItemResponse updateItem(Long id, ItemRequest request) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Barang tidak ditemukan dengan ID: " + id));

        // Check if kode barang is being changed to an existing one
        if (!item.getKodeBarang().equals(request.getKodeBarang())
                && itemRepository.existsByKodeBarang(request.getKodeBarang())) {
            throw new RuntimeException("Kode barang sudah ada: " + request.getKodeBarang());
        }

        item.setKodeBarang(request.getKodeBarang());
        item.setNamaBarang(request.getNamaBarang());
        item.setStok(request.getStok());
        item.setSatuan(request.getSatuan());

        item = itemRepository.save(item);
        return ItemResponse.fromEntity(item);
    }

    @Transactional
    public void deleteItem(Long id) {
        if (!itemRepository.existsById(id)) {
            throw new RuntimeException("Barang tidak ditemukan dengan ID: " + id);
        }
        itemRepository.deleteById(id);
    }
}
