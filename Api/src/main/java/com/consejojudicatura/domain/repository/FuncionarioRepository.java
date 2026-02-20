package com.consejojudicatura.domain.repository;

import com.consejojudicatura.domain.model.Funcionario;
import java.util.List;
import java.util.Optional;

/**
 * Interfaz de repositorio de dominio - Define el contrato
 * Sin dependencias de frameworks de persistencia
 */
public interface FuncionarioRepository {
    
    Funcionario save(Funcionario funcionario);
    
    Optional<Funcionario> findById(Long id);
    
    Optional<Funcionario> findByCedula(String cedula);
    
    List<Funcionario> findAll();
    
    List<Funcionario> findByEstado(Boolean estado);
    
    List<Funcionario> searchByNombresOrApellidos(String searchTerm);
    
    void deleteById(Long id);
    
    boolean existsByCedula(String cedula);
}
