package com.bank.bankingapp.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.bank.bankingapp.entity.Deposit;
import com.bank.bankingapp.service.DepositService;

@RestController
@RequestMapping("/api/deposits")
public class DepositController {

    @Autowired
    private DepositService service;

    @GetMapping("/{accountNumber}")
    public List<Deposit> getDeposits(
            @PathVariable String accountNumber) {
        return service.getDeposits(accountNumber);
    }
}
