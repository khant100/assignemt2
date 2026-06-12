package com.event.controler;

import org.jboss.logging.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.event.service.LedgerService;

@RestController
@RequestMapping("/accounts")
public class AccountController {
    @Autowired private LedgerService ledgerService;

    @GetMapping("/{accountId}/balance")
    public ResponseEntity<Double> getBalance(@PathVariable String accountId,
                                             @RequestHeader(value="X-Trace-Id", required=false) String traceId) {
        MDC.put("traceId", traceId);
        return ResponseEntity.ok(ledgerService.computeBalance(accountId));
    }

    @GetMapping("/health")
    public String health() { return "Account service healthy"; }
}
