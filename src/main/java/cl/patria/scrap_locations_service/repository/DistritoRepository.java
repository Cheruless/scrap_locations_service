package cl.patria.scrap_locations_service.repository;

import cl.patria.scrap_locations_service.model.DistritoDTO;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DistritoRepository extends JpaRepository<DistritoDTO, Integer> {
}
