package com.bank.bankingapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bank.bankingapp.entity.Deposit;
import com.bank.bankingapp.repository.DepositRepository;

@Service
public class DepositService {

    @Autowired
    private DepositRepository repository;

    public List<Deposit> getDeposits(String accountNumber) {
        return repository.findByAccountNumber(accountNumber);
    }
}
