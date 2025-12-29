package com.bank.bankingapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.bankingapp.entity.Card;
import com.bank.bankingapp.entity.CardStatus;
import com.bank.bankingapp.repository.CardRepository;

@Service
public class CardService {

    @Autowired
    private CardRepository cardRepository;

    public Card blockCard(String cardNumber) {
        Card card = cardRepository.findById(cardNumber).orElse(new Card());
        card.setCardNumber(cardNumber);
        card.setStatus(CardStatus.BLOCKED);
        return cardRepository.save(card);
    }

    public Card unblockCard(String cardNumber) {
        Card card = cardRepository.findById(cardNumber).orElse(new Card());
        card.setCardNumber(cardNumber);
        card.setStatus(CardStatus.ACTIVE);

        return cardRepository.save(card);
    }
}
