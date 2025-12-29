package com.bank.bankingapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.bank.bankingapp.entity.NeftTransaction;
import com.bank.bankingapp.service.NeftTransactionService;

@RestController
@RequestMapping("/api/neft")
public class NeftTransactionController {

    @Autowired
    private NeftTransactionService service;

    @PostMapping("/transfer")
    public NeftTransaction transfer(@RequestBody NeftTransaction tx) {
        return service.transfer(tx);
    }
}
