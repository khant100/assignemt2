package controler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import service.LedgerService;

@RestController
@RequestMapping("/accounts")
public class AccountController {
    @Autowired
    private LedgerService ledgerService;

    @GetMapping("/{accountId}/balance")
    public ResponseEntity<Double> getBalance(@PathVariable String accountId) {
        return ResponseEntity.ok(ledgerService.computeBalance(accountId));
    }
}
