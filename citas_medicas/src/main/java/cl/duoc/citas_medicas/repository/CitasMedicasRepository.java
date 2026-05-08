package cl.duoc.citas_medicas.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cl.duoc.citas_medicas.entity.CitasMedicasEntity;

@Repository
public interface CitasMedicasRepository extends JpaRepository<CitasMedicasEntity, Long> {
    // select...
    @Query("SELECT c.hora FROM CitasMedicasEntity c WHERE c.fecha = :fecha AND LOWER(c.profesional) = LOWER(:profesional) AND c.estado = 'ACTIVA'")
    List<String> findHorasReservadas(@Param("fecha") LocalDate fecha, @Param("profesional") String profesional);

    boolean existsByProfesionalIgnoreCase(String profesional);

}
