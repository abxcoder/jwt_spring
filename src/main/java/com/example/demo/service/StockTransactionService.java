package com.example.demo.service;

import com.example.demo.dto.StockTransactionRequest;
import com.example.demo.dto.StockTransactionResponse;
import com.example.demo.entity.Item;
import com.example.demo.entity.StockTransaction;
import com.example.demo.entity.TransactionType;
import com.example.demo.entity.User;
import com.example.demo.repository.ItemRepository;
import com.example.demo.repository.StockTransactionRepository;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StockTransactionService {

    private final StockTransactionRepository transactionRepository;
    private final ItemRepository itemRepository;
    private final UserRepository userRepository;

    @Transactional
    public StockTransactionResponse barangMasuk(StockTransactionRequest request) {
        User currentUser = getCurrentUser();
        Item item = getItemById(request.getItemId());

        // Tambah stok
        item.setStok(item.getStok() + request.getJumlah());
        itemRepository.save(item);

        // Buat transaksi
        StockTransaction transaction = StockTransaction.builder()
                .item(item)
                .user(currentUser)
                .tipeTransaksi(TransactionType.MASUK)
                .jumlah(request.getJumlah())
                .keterangan(request.getKeterangan())
                .build();

        transaction = transactionRepository.save(transaction);
        return StockTransactionResponse.fromEntity(transaction);
    }

    @Transactional
    public StockTransactionResponse barangKeluar(StockTransactionRequest request) {
        User currentUser = getCurrentUser();
        Item item = getItemById(request.getItemId());

        // Cek stok cukup
        if (item.getStok() < request.getJumlah()) {
            throw new RuntimeException("Stok tidak cukup. Stok tersedia: " + item.getStok());
        }

        // Kurangi stok
        item.setStok(item.getStok() - request.getJumlah());
        itemRepository.save(item);

        // Buat transaksi
        StockTransaction transaction = StockTransaction.builder()
                .item(item)
                .user(currentUser)
                .tipeTransaksi(TransactionType.KELUAR)
                .jumlah(request.getJumlah())
                .keterangan(request.getKeterangan())
                .build();

        transaction = transactionRepository.save(transaction);
        return StockTransactionResponse.fromEntity(transaction);
    }

    @Transactional(readOnly = true)
    public List<StockTransactionResponse> getAllTransactions() {
        return transactionRepository.findAllByOrderByCreatedAtDesc().stream()
                .map(StockTransactionResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<StockTransactionResponse> getMyTransactions() {
        User currentUser = getCurrentUser();
        return transactionRepository.findByUserOrderByCreatedAtDesc(currentUser).stream()
                .map(StockTransactionResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<StockTransactionResponse> getTransactionsByType(TransactionType type) {
        return transactionRepository.findByTipeTransaksiOrderByCreatedAtDesc(type).stream()
                .map(StockTransactionResponse::fromEntity)
                .collect(Collectors.toList());
    }

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User tidak ditemukan"));
    }

    private Item getItemById(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Barang tidak ditemukan dengan ID: " + id));
    }
}
