package service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LedgerService {
    @Autowired
    private EventRepository repo;

    public Double computeBalance(String accountId) {
        List<Event> events = repo.findByAccountIdOrderByEventTimestampAsc(accountId);
        double balance = 0;
        for (Event e : events) {
            if ("CREDIT".equalsIgnoreCase(e.getType())) {
                balance += e.getAmount();
            } else if ("DEBIT".equalsIgnoreCase(e.getType())) {
                balance -= e.getAmount();
            }
        }
        return balance;
    }
}
