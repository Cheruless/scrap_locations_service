package cl.patria.scrap_locations_service.controller;

import cl.patria.scrap_locations_service.model.RegionDTO;
import cl.patria.scrap_locations_service.service.RegionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/scrap/regiones")
public class RegionController {
    @Autowired
    private RegionService service;

    @GetMapping
    public ResponseEntity<List<RegionDTO>> returnRegiones(){
        List<RegionDTO> regionDTOList = service.getAll();
        return (!regionDTOList.isEmpty())
                ? ResponseEntity.status(HttpStatus.OK).body(regionDTOList)
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
    }
}
