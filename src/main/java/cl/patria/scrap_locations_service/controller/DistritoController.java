package cl.patria.scrap_locations_service.controller;

import cl.patria.scrap_locations_service.model.DistritoDTO;
import cl.patria.scrap_locations_service.service.DistritoService;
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
@RequestMapping("/api/v1/scrap/distritos")
public class DistritoController {

    @Autowired
    private DistritoService service;

    @GetMapping
    public ResponseEntity<List<DistritoDTO>> returnDistritos() {
        List<DistritoDTO> distritoDTOList = service.getAll();
        return (!distritoDTOList.isEmpty())
                ? ResponseEntity.status(HttpStatus.OK).body(distritoDTOList)
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<DistritoDTO>> returnDistritoById(@PathVariable int id){
        Optional<DistritoDTO> distritoDTO = service.getById(id);
        return (!distritoDTO.isEmpty())
                ? ResponseEntity.status(HttpStatus.OK).body(distritoDTO)
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
    }
}
