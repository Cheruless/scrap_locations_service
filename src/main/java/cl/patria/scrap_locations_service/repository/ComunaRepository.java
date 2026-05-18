package cl.patria.scrap_locations_service.repository;

import cl.patria.scrap_locations_service.model.ComunaDTO;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ComunaRepository extends JpaRepository<ComunaDTO, Integer> {
}
