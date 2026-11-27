package com.ms.finances.controllers;

import com.ms.finances.models.dtos.TransactionResponseDTO;
import com.ms.finances.models.dtos.TransactionSaveDTO;
import com.ms.finances.models.entities.Users;
import com.ms.finances.services.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transaction")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    public ResponseEntity<TransactionResponseDTO> sendMoney(@RequestBody TransactionSaveDTO transactionSaveDTO, @AuthenticationPrincipal Users loggedUser){
        return ResponseEntity.ok(transactionService.sendMoney(transactionSaveDTO, loggedUser.getId()));
    }

    @GetMapping
    public ResponseEntity<Page<TransactionResponseDTO>> findAllUserTransactions(@PageableDefault(page = 0, size = 5, sort = "date") Pageable pageable, @AuthenticationPrincipal Users loggedUser){
        return ResponseEntity.ok(transactionService.findAllUserTransactions(pageable, loggedUser.getId()));
    }
}
