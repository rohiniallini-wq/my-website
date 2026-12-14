
package sakhisetu_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sakhisetu_backend.entity.Feedback;

public interface FeedbackRepository
        extends JpaRepository<Feedback, Integer> {

}
