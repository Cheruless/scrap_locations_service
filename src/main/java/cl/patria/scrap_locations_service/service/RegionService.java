package cl.patria.scrap_locations_service.service;

import cl.patria.scrap_locations_service.model.RegionDTO;

import java.util.List;
import java.util.Optional;

public interface RegionService {
    String uri = "https://opendata.camara.cl/camaradiputados/WServices/WSComun.asmx/retornarRegiones";
    List<RegionDTO> getAll();
    Optional<RegionDTO> getById(int id);
}
