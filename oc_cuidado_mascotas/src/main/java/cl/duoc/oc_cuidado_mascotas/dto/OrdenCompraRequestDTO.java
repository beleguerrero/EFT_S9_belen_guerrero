package cl.duoc.oc_cuidado_mascotas.dto;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrdenCompraRequestDTO {

    @NotBlank(message = "Falta estado")
    @Pattern(regexp = "^(REGISTRADA|CANCELADA|ANULADA|ENTREGADA)$", message = "Estado debe ser: REGISTRADA, CANCELADA, ANULADA o ENTREGADA")
    private String estado;

    @NotNull(message = "Falta fecha")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fecha;

    @NotBlank(message = "Falta comprador")
    private String comprador;
    
    @NotBlank(message = "Falta formaPago")
    @Pattern(regexp = "^(DÉBITO|DEBITO|CRÉDITO|CREDITO|EFECTIVO)$", message = "Forma de pago debe ser: DEBITO, CREDITO o EFECTIVO")
    private String formaPago;
    
    @NotBlank(message = "Falta direccionEnvio")
    private String direccionEnvio;


    @Valid
    @NotEmpty(message = "Falta detalle")
    private List<DetalleRequestDTO> detalles;

}
