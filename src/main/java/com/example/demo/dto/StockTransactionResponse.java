package com.example.demo.dto;

import com.example.demo.entity.StockTransaction;
import com.example.demo.entity.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StockTransactionResponse {

    private Long id;
    private Long itemId;
    private String kodeBarang;
    private String namaBarang;
    private String username;
    private TransactionType tipeTransaksi;
    private Integer jumlah;
    private String keterangan;
    private LocalDateTime createdAt;

    public static StockTransactionResponse fromEntity(StockTransaction transaction) {
        return StockTransactionResponse.builder()
                .id(transaction.getId())
                .itemId(transaction.getItem().getId())
                .kodeBarang(transaction.getItem().getKodeBarang())
                .namaBarang(transaction.getItem().getNamaBarang())
                .username(transaction.getUser().getUsername())
                .tipeTransaksi(transaction.getTipeTransaksi())
                .jumlah(transaction.getJumlah())
                .keterangan(transaction.getKeterangan())
                .createdAt(transaction.getCreatedAt())
                .build();
    }
}
