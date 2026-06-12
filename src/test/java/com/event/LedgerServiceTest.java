package com.event;

import com.event.service.LedgerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class LedgerServiceTest {
    @Autowired
    private LedgerService ledgerService;

    @Test
    void testBalanceComputation() {
        Double balance = ledgerService.computeBalance("acct-123");
        assertEquals(100.0, balance); // assuming CREDIT 150 - DEBIT 50 from data.sql
    }
}
