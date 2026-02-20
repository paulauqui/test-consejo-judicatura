package com.consejojudicatura.infrastructure.persistence.repository;

import com.consejojudicatura.infrastructure.persistence.entity.FuncionarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio JPA de Spring Data
 */
@Repository
public interface SpringDataFuncionarioRepository extends JpaRepository<FuncionarioEntity, Long> {
    
    Optional<FuncionarioEntity> findByCedula(String cedula);
    
    List<FuncionarioEntity> findByEstado(Boolean estado);
    
    @Query("SELECT f FROM FuncionarioEntity f WHERE " +
           "LOWER(f.nombres) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(f.apellidos) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<FuncionarioEntity> searchByNombresOrApellidos(@Param("searchTerm") String searchTerm);
    
    boolean existsByCedula(String cedula);
}
