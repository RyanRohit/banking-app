package com.bank.bankingapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bank.bankingapp.entity.CurrentAccountRequest;

public interface CurrentAccountRequestRepository 
        extends JpaRepository<CurrentAccountRequest, Long> {
}
