package ma.akram.atlasclaims.service;

import ma.akram.atlasclaims.model.Claim;
import ma.akram.atlasclaims.repository.ClaimRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ClaimService {

    public static final String TOPIC_STATUS_CHANGED = "claims.status.changed";
    private final ClaimRepository repository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public ClaimService(ClaimRepository repository, KafkaTemplate<String, String> kafkaTemplate) {
        this.repository = repository;
        this.kafkaTemplate = kafkaTemplate;
    }

    public List<Claim> findAll(Claim.Status status) {
        return status == null ? repository.findAll() : repository.findByStatusOrderByCreatedAtDesc(status);
    }

    @Transactional
    public Claim create(Claim claim) {
        claim.setStatus(Claim.Status.SUBMITTED);
        Claim saved = repository.save(claim);
        publishEvent(saved);
        return saved;
    }

    @Transactional
    public Claim updateStatus(UUID id, Claim.Status nextStatus) {
        Claim existing = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Claim not found: " + id));
        existing.setStatus(nextStatus);
        Claim saved = repository.save(existing);
        publishEvent(saved);
        return saved;
    }

    private void publishEvent(Claim claim) {
        String payload = String.format("{\"claimId\":\"%s\",\"policy\":\"%s\",\"status\":\"%s\"}",
                claim.getId(), claim.getPolicyNumber(), claim.getStatus());
        kafkaTemplate.send(TOPIC_STATUS_CHANGED, String.valueOf(claim.getId()), payload);
    }
}
