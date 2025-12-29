package com.bank.bankingapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bank.bankingapp.repository.NeftTransactionRepository;

@Service
public class ReportService {

    @Autowired
    private NeftTransactionRepository repository;

    public Object getDailyReport() {
        return repository.getDailyReport();
    }
}
