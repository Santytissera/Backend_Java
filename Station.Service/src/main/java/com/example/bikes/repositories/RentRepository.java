package com.example.bikes.repositories;

import com.example.bikes.models.Rent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RentRepository extends JpaRepository<Rent, Long> {
    @Query(value = "select a.* from alquileres a where a.id_cliente = :id_cliente", nativeQuery = true)
    List<Rent> findByCliente(@Param("id_cliente")String idCliente);
}
