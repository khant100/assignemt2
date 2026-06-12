package controller;

import jakarta.validation.Valid;
import com.event.model.Event;
import org.jboss.logging.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import service.EventService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/events")
public class EventController {
    @Autowired private EventService service;

    @PostMapping
    public ResponseEntity<Event> addEvent(@Valid @RequestBody Event event) {
        String traceId = UUID.randomUUID().toString();
        MDC.put("traceId", traceId);
        Event saved = service.saveEvent(event);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Event> getEvent(@PathVariable String id) {
        return ResponseEntity.of(service.findById(id));
    }

    @GetMapping
    public List<Event> getEvents(@RequestParam String account) {
        return service.getEventsByAccount(account);
    }

    @GetMapping("/health")
    public String health() { return "Gateway healthy"; }
}



