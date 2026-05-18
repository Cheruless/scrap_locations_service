package cl.patria.scrap_locations_service.service;

import cl.patria.scrap_locations_service.model.ComunaDTO;

import java.util.List;
import java.util.Optional;

public interface ComunaService {
    String uri = "https://opendata.camara.cl/camaradiputados/WServices/WSComun.asmx/retornarComunas";
    List<ComunaDTO> getAll();
    Optional<ComunaDTO> getById(int id);
}
