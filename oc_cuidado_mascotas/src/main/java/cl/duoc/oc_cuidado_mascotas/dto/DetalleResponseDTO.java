package cl.duoc.oc_cuidado_mascotas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetalleResponseDTO {

    private Long id;
    private String nombre;
    private int cantidad;
    private int valorUnitario;
    // private Long idOrden;

}
