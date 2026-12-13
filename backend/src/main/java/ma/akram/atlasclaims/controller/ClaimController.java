package ma.akram.atlasclaims.controller;

import jakarta.validation.Valid;
import ma.akram.atlasclaims.model.Claim;
import ma.akram.atlasclaims.service.ClaimService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/claims")
@CrossOrigin(origins = "http://localhost:4200")
public class ClaimController {

    private final ClaimService service;

    public ClaimController(ClaimService service) {
        this.service = service;
    }

    @GetMapping
    public List<Claim> list(@RequestParam(required = false) Claim.Status status) {
        return service.findAll(status);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Claim create(@Valid @RequestBody Claim claim) {
        return service.create(claim);
    }

    @PatchMapping("/{id}/status")
    public Claim updateStatus(@PathVariable UUID id, @RequestParam Claim.Status status) {
        return service.updateStatus(id, status);
    }
}
