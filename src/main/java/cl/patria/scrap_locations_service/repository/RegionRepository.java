package cl.patria.scrap_locations_service.repository;

import cl.patria.scrap_locations_service.model.DistritoDTO;
import cl.patria.scrap_locations_service.model.RegionDTO;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Set;

public interface RegionRepository extends JpaRepository<RegionDTO, Integer> {
    List<RegionDTO> findByDistritos(Set<DistritoDTO> distritos);
}
