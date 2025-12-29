package com.bank.bankingapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.bankingapp.entity.CurrentAccountRequest;
import com.bank.bankingapp.repository.CurrentAccountRequestRepository;

@Service
public class CurrentAccountRequestService {

    @Autowired
    private CurrentAccountRequestRepository repository;

    public CurrentAccountRequest createRequest(CurrentAccountRequest request) {
        request.setStatus("PENDING");
        return repository.save(request);
    }
}
