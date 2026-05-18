package cl.patria.scrap_locations_service.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Set;

@Entity
@Table(name = "Distrito")
@Getter
@Setter
@ToString(exclude = {"comunas", "region"})
public class DistritoDTO {
    @Id
    private int id;

    @OneToMany(mappedBy = "distrito", fetch = FetchType.EAGER)
    @JsonIgnoreProperties("distrito")
    Set<ComunaDTO> comunas;

    @ManyToOne
    @JoinColumn(name = "region_id", nullable = true)
    @JsonIgnoreProperties("distritos")
    private RegionDTO region;
}