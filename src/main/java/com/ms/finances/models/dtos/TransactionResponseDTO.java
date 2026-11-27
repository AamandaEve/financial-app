package com.ms.finances.models.dtos;

import com.ms.finances.models.enums.TypeTransactionEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class TransactionResponseDTO {
    private String senderName;
    private String receiverName;
    private BigDecimal value;
    private LocalDateTime date;
    private String pixKey;
    private TypeTransactionEnum typeTransaction;
}
