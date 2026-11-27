package com.ms.finances.services;

import com.ms.finances.models.dtos.TransactionResponseDTO;
import com.ms.finances.models.dtos.TransactionSaveDTO;
import com.ms.finances.models.dtos.UserResponseDTO;
import com.ms.finances.models.entities.Transaction;
import com.ms.finances.models.entities.Users;
import com.ms.finances.models.enums.TypeTransactionEnum;
import com.ms.finances.models.enums.WalletEnum;
import com.ms.finances.models.mappers.TransactionMapper;
import com.ms.finances.repositories.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService{

    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;
    private final UserService userService;
    private final WalletService walletService;

    @Override
    public TransactionResponseDTO sendMoney(TransactionSaveDTO transactionSaveDTO, UUID senderId) {
        Transaction transaction = transactionMapper.toEntity(transactionSaveDTO);

        transaction.setDate(LocalDateTime.now());
        transaction.setReceiverId(walletService.findByPixKey(transaction.getPixKey()).getOwnerId());
        transaction.setSenderId(senderId);

        Users sender = userService.findById(senderId);
        Users receiver = userService.findById(transaction.getReceiverId());

        transaction.setReceiverName(receiver.getName());
        transaction.setSenderName(sender.getName());

        if (validateTransaction(transaction.getValue(), sender.getWallet().getBalance())){
            walletService.updateWallet(WalletEnum.SUBTRACT, sender.getWallet().getId(), transaction.getValue());
            walletService.updateWallet(WalletEnum.ADD, receiver.getWallet().getId(), transaction.getValue());
        }

        TransactionResponseDTO transactionResponseDTO = transactionMapper.toResponse(transaction);
        transactionResponseDTO.setTypeTransaction(TypeTransactionEnum.OUTFLOW);
        transactionRepository.save(transaction);

        return transactionResponseDTO;
    }

    @Override
    public Page<TransactionResponseDTO> findAllUserTransactions(Pageable pageable, UUID userId) {
        Page<Transaction> transactions = transactionRepository.findAllUserTransactions(pageable, userId);

        return transactions.map(transaction -> {
            var response = transactionMapper.toResponse(transaction);

            response.setTypeTransaction(
                    transaction.getSenderId().equals(userId)
                            ? TypeTransactionEnum.OUTFLOW
                            : TypeTransactionEnum.INFLOW
            );
            return response;
        });
    }

    public boolean validateTransaction(BigDecimal value, BigDecimal balance){
        if (!isGreaterThanZero(value) || !isSufficientBalance(value, balance)){
            throw new RuntimeException("Erro ao realizar transação. Consulte os LOGS");
        }else {
            return true;
        }
    }

    public boolean isGreaterThanZero(BigDecimal value){
        if (value.compareTo(BigDecimal.ZERO) <= 0){
            throw new RuntimeException("Não é possível enviar ZERO ou menos");
        }else {
            return true;
        }
    }

    public boolean isSufficientBalance(BigDecimal value, BigDecimal balance){
        if (balance.compareTo(value) < 0){
            throw new RuntimeException("Saldo insuficiente para realizar a transação");
        }else{
            return true;
        }
    }
}
