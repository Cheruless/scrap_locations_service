package cl.patria.scrap_locations_service.service;

import cl.patria.scrap_locations_service.model.DistritoDTO;
import cl.patria.scrap_locations_service.model.RegionDTO;

import java.util.List;
import java.util.Optional;

public interface DistritoService {
    String uri = "https://opendata.camara.cl/camaradiputados/WServices/WSComun.asmx/retornarDistritos";
    List<DistritoDTO> getAll();
    Optional<DistritoDTO> getById(int id);
    void assignRegionToDistrito(int distritoId, RegionDTO region);
}
