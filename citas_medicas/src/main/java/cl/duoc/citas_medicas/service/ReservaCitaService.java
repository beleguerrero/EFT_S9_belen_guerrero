package cl.duoc.citas_medicas.service;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import cl.duoc.citas_medicas.dto.ReservaRequestDTO;
import cl.duoc.citas_medicas.dto.ReservaResponseDTO;
import cl.duoc.citas_medicas.entity.CitasMedicasEntity;
import cl.duoc.citas_medicas.repository.CitasMedicasRepository;

@Service
public class ReservaCitaService {

    private final CitasMedicasRepository citasMedicasRepository;

    public ReservaCitaService(CitasMedicasRepository citasMedicasRepository) {
        this.citasMedicasRepository = citasMedicasRepository;
    }
    
    // get todas
    public List<ReservaResponseDTO> getReservasAll() {
        return citasMedicasRepository.findAll().stream().map(this::toDTO).toList();
    }

    // get por id
    public ReservaResponseDTO getReservaById(Long id) {
        Optional<CitasMedicasEntity> citaMedica = citasMedicasRepository.findById(id);
        return citaMedica.map(this::toDTO).orElse(null);
    }

    // do reserva
    public ReservaResponseDTO createReserva(ReservaRequestDTO reservaRequest) {
        CitasMedicasEntity citaMedica = new CitasMedicasEntity();
        citaMedica.setEstado(reservaRequest.getEstado());
        citaMedica.setFecha(reservaRequest.getFecha());
        citaMedica.setHora(reservaRequest.getHora());
        citaMedica.setPaciente(reservaRequest.getPaciente());
        citaMedica.setProfesional(reservaRequest.getProfesional());
        citaMedica.setActivo(1);

        CitasMedicasEntity createdCita = citasMedicasRepository.save(citaMedica);
        return toDTO(createdCita);

    }

    // solo texto estado reserva
    public String getEstadoReservaById(Long id) {
        return citasMedicasRepository.findById(id).map(CitasMedicasEntity::getEstado).orElse(null);
    }

    // cancelar reserva
    public ReservaResponseDTO doCancelarReserva(Long id) {
		Optional<CitasMedicasEntity> citaMedicaOptional = citasMedicasRepository.findById(id);
		if(citaMedicaOptional.isEmpty()) {
			return null;
		}

		CitasMedicasEntity citaMedica = citaMedicaOptional.get();
		citaMedica.setEstado("CANCELADA");
		
        CitasMedicasEntity savedCita = citasMedicasRepository.save(citaMedica);
        return toDTO(savedCita);
	}

    // DISPONIBILIDAD
    public List<String> getHorariosDisponibles(LocalDate fecha, String profesional) {
        List<String> horarios_disponibles = new ArrayList<>();
        horarios_disponibles.add("08:00");
        horarios_disponibles.add("08:30");
        horarios_disponibles.add("09:00");
        horarios_disponibles.add("09:30");
        horarios_disponibles.add("10:00");
        horarios_disponibles.add("10:30");
        horarios_disponibles.add("11:00");
        horarios_disponibles.add("11:30");
        horarios_disponibles.add("12:00");
        horarios_disponibles.add("12:30");
        horarios_disponibles.add("13:00");
        horarios_disponibles.add("13:30");
        horarios_disponibles.add("14:00");
        horarios_disponibles.add("14:30");
        horarios_disponibles.add("15:00");
        horarios_disponibles.add("15:30");
        horarios_disponibles.add("16:00");
        horarios_disponibles.add("16:30");

        List<String> horarios_reservados = citasMedicasRepository.findHorasReservadas(fecha, profesional);
        
        horarios_disponibles.removeAll(horarios_reservados);
        return horarios_disponibles;
    }

    public boolean isHoraDisponible(LocalDate fecha, String hora, String profesional) {
        List<String> horarios_disponibles = getHorariosDisponibles(fecha, profesional);
        return horarios_disponibles.contains(hora);
    }
 

    public String getDisponibilidadHorariosTexto(LocalDate fecha, String hora, String profesional) {
        boolean existeProfesional = citasMedicasRepository.existsByProfesionalIgnoreCase(profesional);

        if (!existeProfesional) {
            return "No existe profesional";
        }

        if(hora != null) {
            boolean hora_disponible = isHoraDisponible(fecha, hora, profesional);
            String text = "La hora: " + hora + ", para el: " + fecha + " con el profesional: " + profesional;
            if(hora_disponible) {
                return text + ", Sí está disponible";
            }
            return text + ", No está disponible"; 
        }

        String text = "Horarios diponibles para el: " + fecha + " con el profesional: " + profesional;
        String horarios = String.join(", ", getHorariosDisponibles(fecha, profesional));
        return text + " son: " + horarios;
    }


    private ReservaResponseDTO toDTO(CitasMedicasEntity citaMedica) {
        return new ReservaResponseDTO(citaMedica.getId(), citaMedica.getEstado(), citaMedica.getFecha(), citaMedica.getHora(), citaMedica.getPaciente(), citaMedica.getProfesional());
    }
    
}
