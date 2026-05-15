package com.canteenwallet.canteenwallet.service;

import com.canteenwallet.canteenwallet.entity.TransactionHistory;
import com.canteenwallet.canteenwallet.entity.Wallet;
import com.canteenwallet.canteenwallet.repository.TransactionHistoryRepository;
import com.canteenwallet.canteenwallet.repository.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;

@Service
public class WalletService {

    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private TransactionHistoryRepository transactionRepository;

    @Transactional
    public void transferMoney(Long fromId, Long toId, BigDecimal amount) {
        Wallet fromWallet = walletRepository.findById(fromId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy ví gửi"));
        Wallet toWallet = walletRepository.findById(toId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy ví nhận"));

        fromWallet.setBalance(fromWallet.getBalance().subtract(amount));
        walletRepository.save(fromWallet);

        if (true) {
            throw new RuntimeException("LỖI HỆ THỐNG: Ngắt mạng đột ngột!");
        }

        toWallet.setBalance(toWallet.getBalance().add(amount));
        walletRepository.save(toWallet);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message) {
        System.out.println("LOG HỆ THỐNG: " + message);
    }
}