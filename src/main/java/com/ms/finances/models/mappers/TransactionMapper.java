package com.ms.finances.models.mappers;

import com.ms.finances.models.dtos.TransactionResponseDTO;
import com.ms.finances.models.dtos.TransactionSaveDTO;
import com.ms.finances.models.entities.Transaction;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TransactionMapper {

    Transaction toEntity(TransactionSaveDTO transactionSaveDTO);
    TransactionResponseDTO toResponse(Transaction transaction);
    Transaction toReceiverTransaction(Transaction transaction);
}
