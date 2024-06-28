package com.example.bikes.repositories;

import com.example.bikes.models.Alquiler;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlquilerRepository extends JpaRepository<Alquiler, Long> {
    @Query(value = "select a.* from alquileres a where a.id_cliente = :id_cliente", nativeQuery = true)
    List<Alquiler> findByCliente(@Param("id_cliente")String idCliente);
}
