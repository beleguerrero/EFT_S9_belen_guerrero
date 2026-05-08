package cl.duoc.citas_medicas.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import cl.duoc.citas_medicas.dto.ReservaRequestDTO;
// import cl.duoc.citas_medicas.dto.ReservaRequestDTO;
import cl.duoc.citas_medicas.dto.ReservaResponseDTO;
import cl.duoc.citas_medicas.entity.CitasMedicasEntity;
import cl.duoc.citas_medicas.repository.CitasMedicasRepository;

@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas Unitarias - ReservaCitaService")
public class ReservaCitaServiceTest {
    
    @Mock
    private CitasMedicasRepository citasMedicasRepository;

    @InjectMocks
    private ReservaCitaService reservaCitaService;

    private CitasMedicasEntity citasMedicasEntity;
    private ReservaRequestDTO reservaRequestDTO;

    @BeforeEach
    void setUp() {
        citasMedicasEntity = new CitasMedicasEntity();
        citasMedicasEntity.setId(1L);
        citasMedicasEntity.setEstado("ACTIVA");
        citasMedicasEntity.setFecha(LocalDate.of(2026, 1, 10));
        citasMedicasEntity.setHora("10:00");
        citasMedicasEntity.setPaciente("Paciente DeTest");
        citasMedicasEntity.setProfesional("Profesional DeTest");
        citasMedicasEntity.setActivo(1);

        reservaRequestDTO = new ReservaRequestDTO();
        reservaRequestDTO.setEstado("ACTIVA");
        reservaRequestDTO.setFecha(LocalDate.of(2026, 1, 10));
        reservaRequestDTO.setHora("10:00");
        reservaRequestDTO.setPaciente("Paciente DeTest");
        reservaRequestDTO.setProfesional("Profesional DeTest");
    }


    @Test
    @DisplayName("Test obtiene reserva por id cuando existe")
    void testObtieneReservaPorIdCuadoExiste() {
        // arrange
        when(citasMedicasRepository.findById(1L)).thenReturn(Optional.of(citasMedicasEntity));

        // act
        ReservaResponseDTO resultado = reservaCitaService.getReservaById(1L);

        // assert
        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("ACTIVA", resultado.getEstado());
        assertEquals(LocalDate.of(2026, 1, 10), resultado.getFecha());
        assertEquals("10:00", resultado.getHora());
        assertEquals("Paciente DeTest", resultado.getPaciente());
        assertEquals("Profesional DeTest", resultado.getProfesional());
        verify(citasMedicasRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Test retorna null cuando reserva no existe")
    void testRetornaNullCuandoReservaNoExiste() {
        // arrange
        when(citasMedicasRepository.findById(anyLong())).thenReturn(Optional.empty());

        // act
        ReservaResponseDTO resultado = reservaCitaService.getReservaById(99L);

        // assert
        assertNull(resultado);
        verify(citasMedicasRepository, times(1)).findById(99L);
    }

    @Test
    @DisplayName("Test crea una nueva reserva")
    void testCreaNuevaReserva() {
        // arrange
        when(citasMedicasRepository.save(any(CitasMedicasEntity.class))).thenReturn(citasMedicasEntity);

        // act
        ReservaResponseDTO resultado = reservaCitaService.createReserva(reservaRequestDTO);

        // assert
        assertNotNull(resultado);
        assertEquals("ACTIVA", resultado.getEstado());
        assertEquals(LocalDate.of(2026, 1, 10), resultado.getFecha());
        assertEquals("10:00", resultado.getHora());
        assertEquals("Paciente DeTest", resultado.getPaciente());
        assertEquals("Profesional DeTest", resultado.getProfesional());
        verify(citasMedicasRepository, times(1)).save(any(CitasMedicasEntity.class));
    }

    @Test
    @DisplayName("Test cancela reserva por id cuando existe")
    void testCancelaReservaPorIdCuandoExiste() {
        // arrange
        ReservaRequestDTO updateDTO = new ReservaRequestDTO();
        updateDTO.setEstado("CANCELADA");

        CitasMedicasEntity reservaUpdated = new CitasMedicasEntity();
        reservaUpdated.setEstado("CANCELADA");

        when(citasMedicasRepository.findById(1L)).thenReturn(Optional.of(citasMedicasEntity));
        when(citasMedicasRepository.save(any(CitasMedicasEntity.class))).thenReturn(reservaUpdated);

        // act
        ReservaResponseDTO resultado = reservaCitaService.doCancelarReserva(1L);

        // assert
        assertNotNull(resultado);
        assertEquals("CANCELADA", resultado.getEstado());
        verify(citasMedicasRepository, times(1)).findById(1L);
        verify(citasMedicasRepository, times(1)).save(any(CitasMedicasEntity.class));
    }
}
