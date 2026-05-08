package cl.duoc.oc_cuidado_mascotas.controller;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import cl.duoc.oc_cuidado_mascotas.dto.DetalleRequestDTO;
import cl.duoc.oc_cuidado_mascotas.dto.DetalleResponseDTO;
import cl.duoc.oc_cuidado_mascotas.dto.OrdenCompraRequestDTO;
import cl.duoc.oc_cuidado_mascotas.dto.OrdenCompraResponseDTO;
import cl.duoc.oc_cuidado_mascotas.service.OrdenCompraService;
import tools.jackson.databind.ObjectMapper;


@WebMvcTest(OrdenCompraController.class)
@DisplayName("Pruebas Unitarias - OrdenCompraController")
public class OrdenCompraControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private OrdenCompraService ordenCompraService;

    @Autowired
    private ObjectMapper objectMapper;

    private OrdenCompraResponseDTO ordenCompraResponseDTO;
    private DetalleResponseDTO detalleResponseDTO;

    private OrdenCompraRequestDTO ordenCompraRequestDTO;
    private DetalleRequestDTO detalleRequestDTO;

    @BeforeEach
    void setUp() {
        // response
        ordenCompraResponseDTO = new OrdenCompraResponseDTO();
        ordenCompraResponseDTO.setId(1L);
        ordenCompraResponseDTO.setEstado("REGISTRADA");
        ordenCompraResponseDTO.setFecha(LocalDate.of(2026, 1, 10));
        ordenCompraResponseDTO.setComprador("Comprador DeTest");
        ordenCompraResponseDTO.setFormaPago("EFECTIVO");
        ordenCompraResponseDTO.setDireccionEnvio("Dirección DeTest");

        detalleResponseDTO = new DetalleResponseDTO();
        detalleResponseDTO.setId(1L);
        detalleResponseDTO.setNombre("Producto Test");
        detalleResponseDTO.setCantidad(1);
        detalleResponseDTO.setValorUnitario(1000);
        
        ordenCompraResponseDTO.setDetalles(List.of(detalleResponseDTO));


        // request
        ordenCompraRequestDTO = new OrdenCompraRequestDTO();
        ordenCompraRequestDTO.setEstado("REGISTRADA");
        ordenCompraRequestDTO.setFecha(LocalDate.of(2026, 1, 10));
        ordenCompraRequestDTO.setComprador("Comprador DeTest");
        ordenCompraRequestDTO.setFormaPago("EFECTIVO");
        ordenCompraRequestDTO.setDireccionEnvio("Dirección DeTest");

        detalleRequestDTO = new DetalleRequestDTO();
        detalleRequestDTO.setNombre("Producto Test");
        detalleRequestDTO.setCantidad(1);
        detalleRequestDTO.setValorUnitario(1000);

        ordenCompraRequestDTO.setDetalles(List.of(detalleRequestDTO));
    }

    @Test
    @DisplayName("GET /microservicio/ordenes/{id} - Test obtiene orden por id")
    void testObtieneOrdenPorId() throws Exception {
        // arrange
        when(ordenCompraService.getOrdenById(1L)).thenReturn(ordenCompraResponseDTO);

        // act & assert
        mockMvc.perform(get("/microservicio/ordenes/{id}", 1L)
        .contentType(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id", is(1)))
        .andExpect(jsonPath("$.estado", is("REGISTRADA")))
        .andExpect(jsonPath("$.fecha", is("2026-01-10")))
        .andExpect(jsonPath("$.comprador", is("Comprador DeTest")))
        .andExpect(jsonPath("$.formaPago", is("EFECTIVO")))
        .andExpect(jsonPath("$.direccionEnvio", is("Dirección DeTest")))
        .andExpect(jsonPath("$.detalles[0].id", is(1)))
        .andExpect(jsonPath("$.detalles[0].nombre", is("Producto Test")))
        .andExpect(jsonPath("$.detalles[0].cantidad", is(1)))
        .andExpect(jsonPath("$.detalles[0].valorUnitario", is(1000)));

        verify(ordenCompraService, times(1)).getOrdenById(1L);
    }

    @Test
    @DisplayName("GET /microservicio/ordenes/{1} - Test retorna 404 cuando orden no existe")
    void testRetorna404CuandoOrdenNoExiste() throws Exception {
        // arrange
        when(ordenCompraService.getOrdenById(anyLong())).thenReturn(null);

        // act & assert
        mockMvc.perform(get("/microservicio/ordenes/{id}", 99L)
        .contentType(MediaType.APPLICATION_JSON))
        .andExpect(status().isNotFound());

        verify(ordenCompraService, times(1)).getOrdenById(99L);
    }

    @Test
    @DisplayName("POST /microservicio/ordenes - Test crea una nueva orden")
    void testCreaUnaNuevaOrden() throws Exception {
        // arrange
        when(ordenCompraService.createOrden(any(OrdenCompraRequestDTO.class))).thenReturn(ordenCompraResponseDTO);

        // act & assert
        mockMvc.perform(post("/microservicio/ordenes")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(ordenCompraRequestDTO)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id", is(1)))
        .andExpect(jsonPath("$.estado", is("REGISTRADA")))
        .andExpect(jsonPath("$.fecha", is("2026-01-10")))
        .andExpect(jsonPath("$.comprador", is("Comprador DeTest")))
        .andExpect(jsonPath("$.formaPago", is("EFECTIVO")))
        .andExpect(jsonPath("$.direccionEnvio", is("Dirección DeTest")))
        .andExpect(jsonPath("$.detalles[0].id", is(1)))
        .andExpect(jsonPath("$.detalles[0].nombre", is("Producto Test")))
        .andExpect(jsonPath("$.detalles[0].cantidad", is(1)))
        .andExpect(jsonPath("$.detalles[0].valorUnitario", is(1000)));

        verify(ordenCompraService, times(1)).createOrden(any(OrdenCompraRequestDTO.class));
    }

    @Test
    @DisplayName("GET /microservicio/ordenes/{id}/ver-estado - Test obtiene estado de una orden por id cuando existe")
    void testObtieneNombreEstadoDeUnaOrdenPorIdCuandoExiste() throws Exception {
        // arrange
        when(ordenCompraService.getEstadoOrdenById(1L)).thenReturn("REGISTRADA");

        // act & assert
        mockMvc.perform(get("/microservicio/ordenes/{id}/ver-estado", 1L).contentType(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andExpect(content().string("La orden con id: 1 está REGISTRADA"));

        verify(ordenCompraService, times(1)).getEstadoOrdenById(1L);
    }
}
