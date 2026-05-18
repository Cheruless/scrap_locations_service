package cl.patria.scrap_locations_service.controller;

import cl.patria.scrap_locations_service.model.ComunaDTO;
import cl.patria.scrap_locations_service.service.ComunaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/scrap/comunas")
public class ComunaController {

    @Autowired
    private ComunaService service;

    @GetMapping
    public ResponseEntity<List<ComunaDTO>> returnComunas(){
        List<ComunaDTO> comunaDTOList = service.getAll();
        return (!comunaDTOList.isEmpty())
                ? ResponseEntity.status(HttpStatus.OK).body(comunaDTOList)
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<ComunaDTO>> returnComuna(@PathVariable int id){
        Optional<ComunaDTO> comunaDTO = service.getById(id);
        return (comunaDTO.isPresent())
                ? ResponseEntity.status(HttpStatus.OK).body(comunaDTO)
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
    }
}
