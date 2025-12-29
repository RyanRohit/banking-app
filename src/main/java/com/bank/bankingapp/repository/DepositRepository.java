package com.bank.bankingapp.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.bank.bankingapp.entity.Deposit;

public interface DepositRepository
        extends JpaRepository<Deposit, Long> {

    List<Deposit> findByAccountNumber(String accountNumber);
}
