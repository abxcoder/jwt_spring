package com.example.demo.controller;

import com.example.demo.dto.StockTransactionRequest;
import com.example.demo.dto.StockTransactionResponse;
import com.example.demo.entity.TransactionType;
import com.example.demo.service.StockTransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class StockTransactionController {

    private final StockTransactionService transactionService;

    @PostMapping("/masuk")
    public ResponseEntity<StockTransactionResponse> barangMasuk(@Valid @RequestBody StockTransactionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(transactionService.barangMasuk(request));
    }

    @PostMapping("/keluar")
    public ResponseEntity<StockTransactionResponse> barangKeluar(@Valid @RequestBody StockTransactionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(transactionService.barangKeluar(request));
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<StockTransactionResponse>> getAllTransactions() {
        return ResponseEntity.ok(transactionService.getAllTransactions());
    }

    @GetMapping("/my")
    public ResponseEntity<List<StockTransactionResponse>> getMyTransactions() {
        return ResponseEntity.ok(transactionService.getMyTransactions());
    }

    @GetMapping("/masuk")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<StockTransactionResponse>> getTransaksiMasuk() {
        return ResponseEntity.ok(transactionService.getTransactionsByType(TransactionType.MASUK));
    }

    @GetMapping("/keluar")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<StockTransactionResponse>> getTransaksiKeluar() {
        return ResponseEntity.ok(transactionService.getTransactionsByType(TransactionType.KELUAR));
    }
}
