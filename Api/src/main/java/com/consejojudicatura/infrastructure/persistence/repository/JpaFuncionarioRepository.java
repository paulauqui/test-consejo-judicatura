package com.consejojudicatura.infrastructure.persistence.repository;

import com.consejojudicatura.domain.model.Funcionario;
import com.consejojudicatura.domain.repository.FuncionarioRepository;
import com.consejojudicatura.infrastructure.persistence.entity.FuncionarioEntity;
import com.consejojudicatura.infrastructure.persistence.mapper.FuncionarioMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementación del repositorio de dominio usando Spring Data JPA
 * Adaptador entre el dominio y la infraestructura de persistencia
 */
@Repository
public class JpaFuncionarioRepository implements FuncionarioRepository {
    
    private final SpringDataFuncionarioRepository springDataRepository;
    private final FuncionarioMapper mapper;
    
    public JpaFuncionarioRepository(SpringDataFuncionarioRepository springDataRepository, 
                                   FuncionarioMapper mapper) {
        this.springDataRepository = springDataRepository;
        this.mapper = mapper;
    }
    
    @Override
    public Funcionario save(Funcionario funcionario) {
        FuncionarioEntity entity = mapper.toEntity(funcionario);
        FuncionarioEntity savedEntity = springDataRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }
    
    @Override
    public Optional<Funcionario> findById(Long id) {
        return springDataRepository.findById(id)
            .map(mapper::toDomain);
    }
    
    @Override
    public Optional<Funcionario> findByCedula(String cedula) {
        return springDataRepository.findByCedula(cedula)
            .map(mapper::toDomain);
    }
    
    @Override
    public List<Funcionario> findAll() {
        return springDataRepository.findAll().stream()
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<Funcionario> findByEstado(Boolean estado) {
        return springDataRepository.findByEstado(estado).stream()
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<Funcionario> searchByNombresOrApellidos(String searchTerm) {
        return springDataRepository.searchByNombresOrApellidos(searchTerm).stream()
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public void deleteById(Long id) {
        springDataRepository.deleteById(id);
    }
    
    @Override
    public boolean existsByCedula(String cedula) {
        return springDataRepository.existsByCedula(cedula);
    }
}
