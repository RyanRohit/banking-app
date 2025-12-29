package com.bank.bankingapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import com.bank.bankingapp.entity.NeftTransaction;
import com.bank.bankingapp.repository.NeftTransactionRepository;

@Service
public class NeftTransactionService {

    @Autowired
    private NeftTransactionRepository repository;

    public NeftTransaction transfer(NeftTransaction tx) {
        tx.setStatus("SUCCESS");
        tx.setTransactionTime(LocalDateTime.now());
        return repository.save(tx);
    }
}
