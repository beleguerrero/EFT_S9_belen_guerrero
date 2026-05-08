package cl.duoc.oc_cuidado_mascotas.entity;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "orden_compra")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrdenCompraEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String estado;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(nullable = false, length = 255)
    private String comprador;

    @Column(nullable = false, length = 255, name = "forma_pago")
    private String formaPago;

    @Column(nullable = false, length = 255, name = "direccion_envio")
    private String direccionEnvio;

    @Column(nullable = false)
    private Integer activo;

    @OneToMany(mappedBy = "idOrden", cascade = CascadeType.ALL)
    private List<DetalleEntity> detalles;

}
