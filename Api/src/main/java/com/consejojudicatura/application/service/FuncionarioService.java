package com.consejojudicatura.application.service;

import com.consejojudicatura.application.dto.CreateFuncionarioDTO;
import com.consejojudicatura.application.dto.FuncionarioDTO;
import java.util.List;

/**
 * Interfaz del servicio de aplicación - Define los casos de uso
 */
public interface FuncionarioService {
    
    FuncionarioDTO createFuncionario(CreateFuncionarioDTO dto);
    
    FuncionarioDTO updateFuncionario(Long id, CreateFuncionarioDTO dto);
    
    FuncionarioDTO getFuncionarioById(Long id);
    
    FuncionarioDTO getFuncionarioByCedula(String cedula);
    
    List<FuncionarioDTO> getAllFuncionarios();
    
    List<FuncionarioDTO> getFuncionariosByEstado(Boolean estado);
    
    List<FuncionarioDTO> searchFuncionarios(String searchTerm);
    
    void deleteFuncionario(Long id);
    
    FuncionarioDTO cambiarEstado(Long id, Boolean nuevoEstado);
}
