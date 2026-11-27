package com.ms.finances.services;

import com.ms.finances.models.dtos.TransactionResponseDTO;
import com.ms.finances.models.dtos.TransactionSaveDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface TransactionService {
    TransactionResponseDTO sendMoney(TransactionSaveDTO transactionSaveDTO, UUID senderId);
    Page<TransactionResponseDTO> findAllUserTransactions(Pageable pageable, UUID userId);
}
