
package sakhisetu_backend.repository;

import sakhisetu_backend.entity.District;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DistrictRepository extends JpaRepository<District, Integer> {

    List<District> findByStateId(int stateId);
}
