package cl.duoc.oc_cuidado_mascotas.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetalleRequestDTO {
    @NotBlank(message = "Falta nombre")
    private String nombre;

    @NotNull(message = "Falta cantidad")
    @Min(value = 1, message = "La cantidad debe ser mayor a 0")
    private Integer cantidad;

    @NotNull(message = "Falta valor unitario")
    @Min(value = 0, message = "El valor unitario no puede ser negativo")
    private Integer valorUnitario;
}
