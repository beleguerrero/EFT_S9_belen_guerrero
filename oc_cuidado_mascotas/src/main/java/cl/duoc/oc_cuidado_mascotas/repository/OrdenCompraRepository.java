package cl.duoc.oc_cuidado_mascotas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.duoc.oc_cuidado_mascotas.entity.OrdenCompraEntity;

@Repository
public interface OrdenCompraRepository extends JpaRepository<OrdenCompraEntity, Long> {
    // selects...
}
