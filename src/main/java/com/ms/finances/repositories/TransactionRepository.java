package com.ms.finances.repositories;

import com.ms.finances.models.entities.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, UUID> {

    @Query("SELECT t from Transaction t WHERE t.senderId = :userId OR t.receiverId = :userId")
    Page<Transaction> findAllUserTransactions(Pageable pageable, @Param("userId") UUID userId);
}
