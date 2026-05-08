package cl.duoc.oc_cuidado_mascotas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

import org.springframework.hateoas.RepresentationModel;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = true)
public class OrdenCompraResponseDTO extends RepresentationModel<OrdenCompraResponseDTO> {

    private Long id;
    private String estado;
    private LocalDate fecha;
    private String comprador;
    private String formaPago;
    private String direccionEnvio;
    private List<DetalleResponseDTO> detalles;

}
