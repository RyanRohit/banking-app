package com.bank.bankingapp.controller;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.bank.bankingapp.dto.CardRequestDTO;
import com.bank.bankingapp.entity.Card;
import com.bank.bankingapp.service.CardService;

@RestController
@RequestMapping("/api/card")
public class CardController {

    @Autowired
    private CardService cardService;

    @PutMapping("/block")
    public Card blockCard(@Valid @RequestBody CardRequestDTO dto) {
        return cardService.blockCard(dto.getCardNumber());
    }

    @PutMapping("/unblock")
    public Card unblockCard(@Valid @RequestBody CardRequestDTO dto) {
        return cardService.unblockCard(dto.getCardNumber());
    }
}
