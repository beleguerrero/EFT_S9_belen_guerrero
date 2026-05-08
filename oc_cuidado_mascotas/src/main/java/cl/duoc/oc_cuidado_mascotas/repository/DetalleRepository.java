package cl.duoc.oc_cuidado_mascotas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.duoc.oc_cuidado_mascotas.entity.DetalleEntity;

@Repository
public interface DetalleRepository extends JpaRepository<DetalleEntity, Long> {
    // selects...    
}
