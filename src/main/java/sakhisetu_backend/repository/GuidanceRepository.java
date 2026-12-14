
package sakhisetu_backend.repository;

import sakhisetu_backend.entity.Guidance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GuidanceRepository extends JpaRepository<Guidance, Integer> {

    Optional<Guidance> findByCode(String code);
}

