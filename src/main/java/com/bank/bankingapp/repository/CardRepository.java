package com.bank.bankingapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bank.bankingapp.entity.Card;

public interface CardRepository extends JpaRepository<Card, String> {
}
