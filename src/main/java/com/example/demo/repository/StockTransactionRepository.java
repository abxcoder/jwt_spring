package com.example.demo.repository;

import com.example.demo.entity.StockTransaction;
import com.example.demo.entity.TransactionType;
import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StockTransactionRepository extends JpaRepository<StockTransaction, Long> {

    List<StockTransaction> findByUserOrderByCreatedAtDesc(User user);

    List<StockTransaction> findAllByOrderByCreatedAtDesc();

    List<StockTransaction> findByTipeTransaksiOrderByCreatedAtDesc(TransactionType tipeTransaksi);

    List<StockTransaction> findByItemIdOrderByCreatedAtDesc(Long itemId);
}
