package com.ms.finances.services;

import com.ms.finances.models.dtos.WalletResponseDTO;
import com.ms.finances.models.entities.Users;
import com.ms.finances.models.entities.Wallet;
import com.ms.finances.models.enums.WalletEnum;
import com.ms.finances.repositories.WalletRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WalletServiceImpl implements WalletService {

    private final WalletRepository walletRepository;

    @Override
    @Transactional
    public Wallet saveUserWallet(Users user) {
        Wallet wallet = new Wallet();
        wallet.setBalance(BigDecimal.ZERO);
        wallet.setOwnerId(user.getId());
        wallet.setPixKey(user.getName().trim().toLowerCase() + "-chave-pix");
        return walletRepository.save(wallet);
    }

    @Override
    @Transactional
    public void updateWallet(WalletEnum walletEnum, UUID walletId, BigDecimal value){
        Wallet wallet = walletRepository.findById(walletId).orElseThrow(() -> new RuntimeException("Carteira não encontrada"));

        if (walletEnum == WalletEnum.ADD){
            addToWallet(wallet, value);
        }
        if (walletEnum == WalletEnum.SUBTRACT){
            subtractFromWallet(wallet, value);
        }

        walletRepository.save(wallet);
    }

    @Override
    public void addToWallet(Wallet wallet, BigDecimal value) {
        wallet.setBalance(wallet.getBalance().add(value));
    }

    @Override
    public void subtractFromWallet(Wallet wallet, BigDecimal value) {
        wallet.setBalance(wallet.getBalance().subtract(value));
    }

    @Override
    public Wallet findByPixKey(String pixKey) {
        return walletRepository.findByPixKey(pixKey).orElseThrow(() -> new RuntimeException("Chave Pix não encontrada"));
    }
}
