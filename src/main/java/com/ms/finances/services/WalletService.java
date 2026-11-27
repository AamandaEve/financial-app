package com.ms.finances.services;

import com.ms.finances.models.entities.Users;
import com.ms.finances.models.entities.Wallet;
import com.ms.finances.models.enums.WalletEnum;

import java.math.BigDecimal;
import java.util.UUID;

public interface WalletService {
    Wallet saveUserWallet(Users user);
    void updateWallet(WalletEnum walletEnum, UUID walletId, BigDecimal value);
    void addToWallet(Wallet wallet, BigDecimal value);
    void subtractFromWallet(Wallet wallet, BigDecimal value);
    Wallet findByPixKey(String pixKey);
}
