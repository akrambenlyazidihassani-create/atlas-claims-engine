package ma.akram.atlasclaims.repository;

import ma.akram.atlasclaims.model.Claim;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface ClaimRepository extends JpaRepository<Claim, UUID> {
    List<Claim> findByStatusOrderByCreatedAtDesc(Claim.Status status);
}
