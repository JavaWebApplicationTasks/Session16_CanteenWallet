package com.canteenwallet.canteenwallet.repository;

import com.canteenwallet.canteenwallet.entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WalletRepository extends JpaRepository<Wallet, Long> {
}