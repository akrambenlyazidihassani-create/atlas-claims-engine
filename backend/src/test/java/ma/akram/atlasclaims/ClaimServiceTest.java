package ma.akram.atlasclaims;

import ma.akram.atlasclaims.model.Claim;
import ma.akram.atlasclaims.repository.ClaimRepository;
import ma.akram.atlasclaims.service.ClaimService;
import org.junit.jupiter.api.Test;
import org.springframework.kafka.core.KafkaTemplate;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class ClaimServiceTest {

    @Test
    void shouldUpdateClaimStatusAndPublishKafkaEvent() {
        ClaimRepository repo = mock(ClaimRepository.class);
        @SuppressWarnings("unchecked")
        KafkaTemplate<String, String> kafka = mock(KafkaTemplate.class);
        ClaimService service = new ClaimService(repo, kafka);

        UUID id = UUID.randomUUID();
        Claim claim = new Claim();
        claim.setId(id);
        claim.setPolicyNumber("POL-MA-2026-001");
        claim.setHolderName("Akram Benlyazidi");
        claim.setCategory("AUTO");
        claim.setAmountMad(new BigDecimal("4500.00"));

        when(repo.findById(id)).thenReturn(Optional.of(claim));
        when(repo.save(any(Claim.class))).thenAnswer(inv -> inv.getArgument(0));

        Claim updated = service.updateStatus(id, Claim.Status.APPROVED);

        assertEquals(Claim.Status.APPROVED, updated.getStatus());
        verify(kafka, times(1)).send(eq(ClaimService.TOPIC_STATUS_CHANGED), eq(id.toString()), anyString());
    }
}
