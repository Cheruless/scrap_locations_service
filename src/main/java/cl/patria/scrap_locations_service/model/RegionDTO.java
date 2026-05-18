package cl.patria.scrap_locations_service.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Set;

@Entity
@Table(name = "Region")
@Getter
@Setter
@ToString(exclude = "distritos")
public class RegionDTO {
    @Id
    private int id;
    @Column(name = "nombre") private String nombre;
    @Column(name = "numero") private String numRomano;

    @OneToMany(mappedBy = "region", fetch = FetchType.EAGER)
    Set<DistritoDTO> distritos;
}
