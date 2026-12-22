package com.kirthika.resolveit;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketRepository repo;

    public TicketController(TicketRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Ticket> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Ticket create(@Valid @RequestBody Ticket ticket) {
        ticket.setId(null);
        ticket.setStatus(Ticket.Status.OPEN);
        return repo.save(ticket);
    }
    @GetMapping("/{id}")
    public Ticket getOne(@PathVariable Long id) {
        return repo.findById(id).orElseThrow();
    }

    @PutMapping("/{id}/status")
    public Ticket updateStatus(@PathVariable Long id,
                               @RequestParam Ticket.Status status) {
        Ticket ticket = repo.findById(id).orElseThrow();
        ticket.setStatus(status);
        return repo.save(ticket);
    }

    @PutMapping("/{id}/assign")
    public Ticket assign(@PathVariable Long id,
                         @RequestParam Long agentId) {
        Ticket ticket = repo.findById(id).orElseThrow();
        ticket.setAssignedTo(agentId);
        return repo.save(ticket);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
