package cl.duoc.citas_medicas.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.duoc.citas_medicas.dto.ReservaRequestDTO;
import cl.duoc.citas_medicas.dto.ReservaResponseDTO;
import cl.duoc.citas_medicas.dto.DisponibilidadRequestDTO;
// import cl.duoc.citas_medicas.dto.ReservaCitaDTO;
import cl.duoc.citas_medicas.service.ReservaCitaService;
import jakarta.validation.Valid;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;


@RestController
@RequestMapping("/microservicio/reservas")
public class ReservaCitaController {
    private final ReservaCitaService service;

    public ReservaCitaController(ReservaCitaService service) {
        this.service = service;
    }

    // get
    @GetMapping
    public ResponseEntity<List<ReservaResponseDTO>> readAll() {
        List<ReservaResponseDTO> reservas = service.getReservasAll();
        reservas.forEach(this::agregarLinks);
        return ResponseEntity.ok(reservas);
    }

    // get id
    @GetMapping("/{id}")
    public ResponseEntity<?> read(@PathVariable Long id) {
        ReservaResponseDTO reserva = service.getReservaById(id);

        if(reserva == null) {
            return ResponseEntity.status(404).body("No se encontró reserva con id: " + id);
        }

        agregarLinks(reserva);
        return ResponseEntity.ok(reserva);
    }

    // Programación de nuevas citas
    @PostMapping
    public ResponseEntity<?> doReserva(@Valid @RequestBody ReservaRequestDTO request) {
        boolean is_diponible = service.isHoraDisponible(request.getFecha(), request.getHora(), request.getProfesional());
        if(!is_diponible) {
            return ResponseEntity.badRequest().body("No se puede generar hora");
        }
        ReservaResponseDTO creada = service.createReserva(request);

        agregarLinks(creada);
        return ResponseEntity.ok(creada);
    }

    // Cancelación de citas
    @PutMapping("/{id}/cancelar")
    public ResponseEntity<?> doCancelar(@PathVariable Long id) {
        String estado_nombre = service.getEstadoReservaById(id);

        if(estado_nombre == null) {
            return ResponseEntity.status(404).body("No se encontró reserva con id: " + id);
        }

        if(estado_nombre.equals("CANCELADA")) {
            return ResponseEntity.badRequest().body("No se puede volver a cancelar la reserva con id: " + id);
        }

        if(estado_nombre.equals("FINALIZADA")) {
            return ResponseEntity.badRequest().body("No se puede cancelar una reserva ya finalizada");
        }

        ReservaResponseDTO cancelada = service.doCancelarReserva(id);

        agregarLinks(cancelada);
        return ResponseEntity.ok(cancelada);
    }

    // Consulta de disponibilidad de horarios
    // si recibe hora, entonces muestra mensaje de disponibilidad, si no despliega todos los horarios disponibles
    @GetMapping("ver-disponibilidad")
    public ResponseEntity<?> getDisponibilidad(@Valid DisponibilidadRequestDTO request) {
        LocalDate fecha = LocalDate.parse(request.getFecha());
        String horarios_disponible = service.getDisponibilidadHorariosTexto(fecha, request.getHora(), request.getProfesional());
        return ResponseEntity.ok(horarios_disponible);
    }


    private void agregarLinks(ReservaResponseDTO reserva) {
        reserva.add(linkTo(methodOn(ReservaCitaController.class).readAll()).withRel("reservas"));
        reserva.add(linkTo(methodOn(ReservaCitaController.class).read(reserva.getId())).withSelfRel());
        reserva.add(linkTo(methodOn(ReservaCitaController.class).doCancelar(reserva.getId())).withRel("cancelar"));
        // reserva.add(linkTo(methodOn(ReservaCitaController.class).getDisponibilidad(null)).withRel("disponibilidad"));
    }
}
