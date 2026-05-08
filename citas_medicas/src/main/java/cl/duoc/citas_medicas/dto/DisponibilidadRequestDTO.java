package cl.duoc.citas_medicas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class DisponibilidadRequestDTO {

    @NotBlank(message = "Falta fecha")
    @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "Fecha inválida (yyyy-MM-dd)")
    private String fecha;

    @Pattern(regexp = "^(0[8-9]|1[0-6]):(00|30)$", message = "Hora inválida (solo entre 08:00 y 16:30)")
    private String hora;

    @NotBlank(message = "Falta profesional")
    private String profesional;

}
