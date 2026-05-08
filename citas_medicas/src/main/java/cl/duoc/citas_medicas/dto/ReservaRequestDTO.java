package cl.duoc.citas_medicas.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class ReservaRequestDTO {

    @NotBlank(message = "Falta estado")
    @Pattern(regexp = "^(ACTIVA|CANCELADA|FINALIZADA)$", message = "Estado debe ser: ACTIVA, CANCELADA o FINALIZADA")
    private String estado;

    @NotNull(message = "Falta fecha")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fecha;

    @NotBlank(message = "Falta hora")
    @Pattern(regexp = "^(0[8-9]|1[0-6]):(00|30)$", message = "Hora inválida (solo entre 08:00 y 16:30)")
    private String hora;

    @NotBlank(message = "Falta paciente")
    private String paciente;

    @NotBlank(message = "Falta profesional")
    private String profesional;

}
