package cl.patria.scrap_locations_service.service.impl;

import cl.patria.scrap_locations_service.model.RegionDTO;
import cl.patria.scrap_locations_service.repository.ComunaRepository;
import cl.patria.scrap_locations_service.repository.RegionRepository;
import cl.patria.scrap_locations_service.service.DistritoService;
import cl.patria.scrap_locations_service.service.RegionService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.parser.Parser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.*;

@Service
public class IRegionService implements RegionService {

    private static boolean savedFlag = false;

    @Autowired
    private RegionRepository regionRepository;
    @Autowired
    private ComunaRepository comunaRepository;
    @Autowired
    private DistritoService distritoService;

    @PersistenceContext
    private EntityManager entityManager; // Inyectar el gestor de persistencia

    private final WebClient webClient;

    public IRegionService(WebClient webClient) {
        this.webClient = webClient;
    }

    private List<RegionDTO> getRegionFromXML() {
        String xmlContent = webClient.get()
                .uri(uri)
                .retrieve()
                .bodyToMono(String.class)
                .block();

        List<RegionDTO> regiones = new ArrayList<>();

        if (xmlContent != null) {
            Document doc = Jsoup.parse(xmlContent, "", Parser.xmlParser());

            for (Element regionElement : doc.selectXpath("//Region")) {
                RegionDTO regionBuffer = new RegionDTO();

                String idElement = regionElement.selectXpath("./Numero").first().text();
                regionBuffer.setId(Integer.parseInt(idElement));

                String numRomanoElement = regionElement.selectXpath("./NumeroRomano").text();
                regionBuffer.setNumRomano(numRomanoElement);

                String nombreElement = regionElement.selectXpath("./Nombre").first().text();
                regionBuffer.setNombre(nombreElement);

                regionRepository.save(regionBuffer);
                regiones.add(regionBuffer);

                Set<Integer> distritosProcesados = new HashSet<>();

                // Buscar todas las comunas pertenecientes a esta región
                for (Element comunaElement : regionElement.selectXpath(".//Comuna")) {
                    String idComunaStr = comunaElement.selectXpath("./Numero").text();
                    int idComuna = Integer.parseInt(idComunaStr);

                    // Buscamos comuna en base de datos
                    comunaRepository.findById(idComuna).ifPresent(comunaBD -> {
                        if (comunaBD.getDistrito() != null) {
                            int distritoId = comunaBD.getDistrito().getId();

                            // Si no hemos asociado este distrito a la región en esta vuelta
                            if (!distritosProcesados.contains(distritoId)) {
                                distritoService.assignRegionToDistrito(distritoId, regionBuffer);
                                distritosProcesados.add(distritoId);
                            }
                        }
                    });
                }
            }
        }
        return regiones;
    }

    @Override
    @Transactional
    public List<RegionDTO> getAll() {
        List<RegionDTO> regionDTOList = getRegionFromXML();

        if (!savedFlag && !regionDTOList.isEmpty()) {
            for (RegionDTO r : regionDTOList){
                Optional<RegionDTO> region = regionRepository.findById(r.getId());
                if (region.isEmpty())
                    regionRepository.save(r);
            }
            savedFlag = true;

            // Obliga a Hibernate a realizar los SELECT combinando las tablas reales.
            entityManager.flush();
            entityManager.clear();
        }

        return regionRepository.findAll();
    }

    @Override
    public Optional<RegionDTO> getById(int id) {
        return regionRepository.findById(id);
    }
}
