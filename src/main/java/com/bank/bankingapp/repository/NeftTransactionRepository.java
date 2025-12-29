package com.bank.bankingapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.bank.bankingapp.entity.NeftTransaction;

public interface NeftTransactionRepository
        extends JpaRepository<NeftTransaction, Long> {

    @Query("""
        SELECT COUNT(n), SUM(n.amount)
        FROM NeftTransaction n
        WHERE DATE(n.transactionTime) = CURRENT_DATE
    """)
    Object getDailyReport();
}
