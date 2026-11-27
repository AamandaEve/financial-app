package com.ms.finances.models.entities;

import com.ms.finances.models.enums.TypeTransactionEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable = false)
    private UUID senderId;
    private String senderName;
    private String receiverName;
    @Column(nullable = false)
    private UUID receiverId;
    @Positive
    private BigDecimal value;
    private LocalDateTime date;
    private String pixKey;
}
