package cl.duoc.oc_cuidado_mascotas.service;

import org.springframework.stereotype.Service;

import cl.duoc.oc_cuidado_mascotas.dto.DetalleResponseDTO;
import cl.duoc.oc_cuidado_mascotas.dto.OrdenCompraRequestDTO;
import cl.duoc.oc_cuidado_mascotas.dto.OrdenCompraResponseDTO;
import cl.duoc.oc_cuidado_mascotas.entity.DetalleEntity;
import cl.duoc.oc_cuidado_mascotas.entity.OrdenCompraEntity;
import cl.duoc.oc_cuidado_mascotas.repository.OrdenCompraRepository;

import java.util.List;
import java.util.Optional;

@Service
public class OrdenCompraService {
    
    private final OrdenCompraRepository ordenCompraRepository;

    public OrdenCompraService(OrdenCompraRepository ordenCompraRepository) {
        this.ordenCompraRepository = ordenCompraRepository;
    }

    // get todas
    public List<OrdenCompraResponseDTO> getOrdenesAll() {
        return ordenCompraRepository.findAll().stream().map(this::toDTO).toList();
    }

    // get por id
    public OrdenCompraResponseDTO getOrdenById(Long id) {
        Optional<OrdenCompraEntity> ordenCompra = ordenCompraRepository.findById(id);
        return ordenCompra.map(this::toDTO).orElse(null);
    }

    // do orden
    public OrdenCompraResponseDTO createOrden(OrdenCompraRequestDTO ordenRequest) {
        OrdenCompraEntity ordenCompra = new OrdenCompraEntity();
        
        String forma_pago = ordenRequest.getFormaPago();
        if(forma_pago.equals("DEBITO")) {
            forma_pago = "DÉBITO";
        }
        if(forma_pago.equals("CREDITO")) {
            forma_pago = "CRÉDITO";
        }

        ordenCompra.setEstado(ordenRequest.getEstado());
        ordenCompra.setFecha(ordenRequest.getFecha());
        ordenCompra.setComprador(ordenRequest.getComprador());
        ordenCompra.setFormaPago(forma_pago);
        ordenCompra.setDireccionEnvio(ordenRequest.getDireccionEnvio());
        ordenCompra.setActivo(1);

        List<DetalleEntity> detalles = ordenRequest.getDetalles().stream().map(detalleRequest -> {
            DetalleEntity detalle = new DetalleEntity();
            detalle.setNombre(detalleRequest.getNombre());
            detalle.setCantidad(detalleRequest.getCantidad());
            detalle.setValorUnitario(detalleRequest.getValorUnitario());
            detalle.setActivo(1);
            detalle.setIdOrden(ordenCompra);
            return detalle;
        }).toList();
        ordenCompra.setDetalles(detalles);

        OrdenCompraEntity createdOrden = ordenCompraRepository.save(ordenCompra);
        return toDTO(createdOrden);
    }

    // solo texto estado orden
    public String getEstadoOrdenById(Long id) {
        return ordenCompraRepository.findById(id).map(OrdenCompraEntity::getEstado).orElse(null);
    }

    private OrdenCompraResponseDTO toDTO(OrdenCompraEntity ordenCompra) {
        List<DetalleResponseDTO> detalles = ordenCompra.getDetalles().stream().map(this::toDetalleDTO).toList();
        return new OrdenCompraResponseDTO(ordenCompra.getId(), ordenCompra.getEstado(), ordenCompra.getFecha(), ordenCompra.getComprador(), ordenCompra.getFormaPago(), ordenCompra.getDireccionEnvio(), detalles);
    }

    private DetalleResponseDTO toDetalleDTO(DetalleEntity detalle) {
        return DetalleResponseDTO.builder().id(detalle.getId()).nombre(detalle.getNombre()).cantidad(detalle.getCantidad()).valorUnitario(detalle.getValorUnitario()).build();
    }
}
