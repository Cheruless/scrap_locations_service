package cl.patria.scrap_locations_service.service.impl;

import cl.patria.scrap_locations_service.model.ComunaDTO;
import cl.patria.scrap_locations_service.repository.ComunaRepository;
import cl.patria.scrap_locations_service.service.ComunaService;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.parser.Parser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class IComunaService implements ComunaService {

    private static boolean savedFlag = false;

    @Autowired
    private ComunaRepository repo;
    private final WebClient webClient;

    public IComunaService(WebClient webClient) {
        this.webClient = webClient;
    }

    private List<ComunaDTO> getComunaFromXML() {
        String xmlContent = webClient.get()
                .uri(uri)
                .retrieve()
                .bodyToMono(String.class)
                .block();

        List<ComunaDTO> comunas = new ArrayList<>();

        if (xmlContent != null) {
            Document doc = Jsoup.parse(xmlContent, "", Parser.xmlParser());

            for (Element e : doc.selectXpath("//Comuna")) {
                ComunaDTO comunaBuffer = new ComunaDTO();

                // Id de Comuna
                String idElement = e.selectXpath("./Numero").text();
                comunaBuffer.setId(Integer.parseInt(idElement));

                String nombre = e.selectXpath("./Nombre").text();
                comunaBuffer.setNombre(nombre);

                comunas.add(comunaBuffer);
            }
        }

        return comunas;
    }

    @Override
    public List<ComunaDTO> getAll() {
        List<ComunaDTO> comunaDTOList = getComunaFromXML();

        if (!savedFlag && !comunaDTOList.isEmpty()) {
            for (ComunaDTO c : comunaDTOList) {
                Optional<ComunaDTO> comuna = repo.findById(c.getId());
                if (comuna.isEmpty())
                    repo.save(c);
            }
            savedFlag = true;
        }

        return repo.findAll();
    }

    @Override
    public Optional<ComunaDTO> getById(int id) {
        return repo.findById(id);
    }
}
