package com.consejojudicatura.application.service;

import com.consejojudicatura.application.dto.CreateFuncionarioDTO;
import com.consejojudicatura.application.dto.FuncionarioDTO;
import com.consejojudicatura.domain.model.Funcionario;
import com.consejojudicatura.domain.repository.FuncionarioRepository;
import com.consejojudicatura.infrastructure.exception.FuncionarioNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementación del servicio de aplicación
 * Coordina los casos de uso del dominio
 */
@Service
@Transactional
public class FuncionarioServiceImpl implements FuncionarioService {
    
    private final FuncionarioRepository repository;
    
    public FuncionarioServiceImpl(FuncionarioRepository repository) {
        this.repository = repository;
    }
    
    @Override
    public FuncionarioDTO createFuncionario(CreateFuncionarioDTO dto) {
        // Validar que la cédula no exista
        if (repository.existsByCedula(dto.getCedula())) {
            throw new IllegalArgumentException("Ya existe un funcionario con la cédula: " + dto.getCedula());
        }
        
        // Crear entidad de dominio
        Funcionario funcionario = new Funcionario(
            dto.getCedula(),
            dto.getNombres(),
            dto.getApellidos(),
            dto.getCargo(),
            dto.getEstado()
        );
        
        // Validar reglas de dominio
        funcionario.validar();
        
        // Persistir
        Funcionario savedFuncionario = repository.save(funcionario);
        
        // Retornar DTO
        return toDTO(savedFuncionario);
    }
    
    @Override
    public FuncionarioDTO updateFuncionario(Long id, CreateFuncionarioDTO dto) {
        Funcionario funcionario = repository.findById(id)
            .orElseThrow(() -> new FuncionarioNotFoundException("Funcionario no encontrado con ID: " + id));
        
        // Validar que la cédula no esté siendo usada por otro funcionario
        repository.findByCedula(dto.getCedula()).ifPresent(existing -> {
            if (!existing.getId().equals(id)) {
                throw new IllegalArgumentException("La cédula ya está siendo usada por otro funcionario");
            }
        });
        
        // Actualizar datos
        funcionario.setCedula(dto.getCedula());
        funcionario.setNombres(dto.getNombres());
        funcionario.setApellidos(dto.getApellidos());
        funcionario.setCargo(dto.getCargo());
        funcionario.setEstado(dto.getEstado());
        
        // Validar reglas de dominio
        funcionario.validar();
        
        // Persistir
        Funcionario updatedFuncionario = repository.save(funcionario);
        
        return toDTO(updatedFuncionario);
    }
    
    @Override
    @Transactional(readOnly = true)
    public FuncionarioDTO getFuncionarioById(Long id) {
        Funcionario funcionario = repository.findById(id)
            .orElseThrow(() -> new FuncionarioNotFoundException("Funcionario no encontrado con ID: " + id));
        return toDTO(funcionario);
    }
    
    @Override
    @Transactional(readOnly = true)
    public FuncionarioDTO getFuncionarioByCedula(String cedula) {
        Funcionario funcionario = repository.findByCedula(cedula)
            .orElseThrow(() -> new FuncionarioNotFoundException("Funcionario no encontrado con cédula: " + cedula));
        return toDTO(funcionario);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<FuncionarioDTO> getAllFuncionarios() {
        return repository.findAll().stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<FuncionarioDTO> getFuncionariosByEstado(Boolean estado) {
        return repository.findByEstado(estado).stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<FuncionarioDTO> searchFuncionarios(String searchTerm) {
        return repository.searchByNombresOrApellidos(searchTerm).stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public void deleteFuncionario(Long id) {
        if (!repository.findById(id).isPresent()) {
            throw new FuncionarioNotFoundException("Funcionario no encontrado con ID: " + id);
        }
        repository.deleteById(id);
    }
    
    @Override
    public FuncionarioDTO cambiarEstado(Long id, Boolean nuevoEstado) {
        Funcionario funcionario = repository.findById(id)
            .orElseThrow(() -> new FuncionarioNotFoundException("Funcionario no encontrado con ID: " + id));
        
        funcionario.setEstado(nuevoEstado);
        Funcionario updatedFuncionario = repository.save(funcionario);
        
        return toDTO(updatedFuncionario);
    }
    
    // Mapper método privado
    private FuncionarioDTO toDTO(Funcionario funcionario) {
        return new FuncionarioDTO(
            funcionario.getId(),
            funcionario.getCedula(),
            funcionario.getNombres(),
            funcionario.getApellidos(),
            funcionario.getCargo(),
            funcionario.getEstado()
        );
    }
}
