package com.bank.bankingapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.bank.bankingapp.entity.CurrentAccountRequest;
import com.bank.bankingapp.service.CurrentAccountRequestService;

@RestController
@RequestMapping("/api/current-account")
public class CurrentAccountRequestController {

    @Autowired
    private CurrentAccountRequestService service;

    @PostMapping("/request")
    public CurrentAccountRequest openAccount(
            @RequestBody CurrentAccountRequest request) {
        return service.createRequest(request);
    }
}
