package cl.patria.scrap_locations_service.service.impl;

import cl.patria.scrap_locations_service.model.ComunaDTO;
import cl.patria.scrap_locations_service.model.DistritoDTO;
import cl.patria.scrap_locations_service.model.RegionDTO;
import cl.patria.scrap_locations_service.repository.DistritoRepository;
import cl.patria.scrap_locations_service.service.DistritoService;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.parser.Parser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.*;

@Service
public class IDistritoService implements DistritoService {

    private static boolean savedFlag = false;

    @Autowired
    private DistritoRepository repo;
    private final WebClient webClient;

    public IDistritoService(WebClient webClient) {
        this.webClient = webClient;
    }

    @Override
    public List<DistritoDTO> getAll() {
        return repo.findAll();
    }

    @Override
    public Optional<DistritoDTO> getById(int id) {
        return repo.findById(id);
    }

    @Override
    public void assignRegionToDistrito(int distritoId, RegionDTO region) {
        repo.findById(distritoId).ifPresent(distrito -> {
            distrito.setRegion(region);
            repo.save(distrito);
        });
    }
}
