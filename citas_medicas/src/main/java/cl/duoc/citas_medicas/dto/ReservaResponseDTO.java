package cl.duoc.citas_medicas.dto;

import java.time.LocalDate;

import org.springframework.hateoas.RepresentationModel;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ReservaResponseDTO extends RepresentationModel<ReservaResponseDTO> {

    private Long id;
    private String estado;
    private LocalDate fecha;
    private String hora;
    private String paciente;
    private String profesional;
    // private Integer activo;

}
