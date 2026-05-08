package cl.duoc.oc_cuidado_mascotas.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.duoc.oc_cuidado_mascotas.dto.OrdenCompraRequestDTO;
import cl.duoc.oc_cuidado_mascotas.dto.OrdenCompraResponseDTO;
import cl.duoc.oc_cuidado_mascotas.service.OrdenCompraService;
import jakarta.validation.Valid;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;


@RestController
@RequestMapping("/microservicio/ordenes")
public class OrdenCompraController {
    private final OrdenCompraService service;

    public OrdenCompraController(OrdenCompraService service) {
        this.service = service;
    }
    
    
    // Consulta de órdenes
    @GetMapping
    public ResponseEntity<List<OrdenCompraResponseDTO>> readAll() {
        List<OrdenCompraResponseDTO> ordenes = service.getOrdenesAll();
        ordenes.forEach(this::agregarLinks);
        return ResponseEntity.ok(ordenes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> read(@PathVariable Long id) {
        OrdenCompraResponseDTO orden = service.getOrdenById(id);

        if(orden == null) {
            return ResponseEntity.status(404).body("No se encontró orden con id: " + id);
        }

        agregarLinks(orden);
        return ResponseEntity.ok(orden);
    }

    // Creación de órdenes
    @PostMapping
    public ResponseEntity<?> doOrden(@Valid @RequestBody OrdenCompraRequestDTO request) {
        OrdenCompraResponseDTO creada = service.createOrden(request);

        agregarLinks(creada);
        return ResponseEntity.ok(creada);
    }

    // Consulta del estado de una orden
    @GetMapping("/{id}/ver-estado")
    public ResponseEntity<?> getEstado(@PathVariable Long id) {
        String estado_nombre = service.getEstadoOrdenById(id);

        if(estado_nombre == null) {
            return ResponseEntity.status(404).body("No se encontró orden con id: " + id);
        }
        return ResponseEntity.ok("La orden con id: " + id + " está " + estado_nombre);
    }


    private void agregarLinks(OrdenCompraResponseDTO orden) {
        orden.add(linkTo(methodOn(OrdenCompraController.class).readAll()).withRel("ordenes"));
        orden.add(linkTo(methodOn(OrdenCompraController.class).read(orden.getId())).withSelfRel());
    }
}
