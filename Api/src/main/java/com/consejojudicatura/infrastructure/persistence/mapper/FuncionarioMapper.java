package com.consejojudicatura.infrastructure.persistence.mapper;

import com.consejojudicatura.domain.model.Funcionario;
import com.consejojudicatura.infrastructure.persistence.entity.FuncionarioEntity;
import org.springframework.stereotype.Component;

/**
 * Mapper entre modelo de dominio y entidad de persistencia
 * Mantiene la separación de capas según DDD
 */
@Component
public class FuncionarioMapper {
    
    public Funcionario toDomain(FuncionarioEntity entity) {
        if (entity == null) {
            return null;
        }
        
        return new Funcionario(
            entity.getId(),
            entity.getCedula(),
            entity.getNombres(),
            entity.getApellidos(),
            entity.getCargo(),
            entity.getEstado()
        );
    }
    
    public FuncionarioEntity toEntity(Funcionario domain) {
        if (domain == null) {
            return null;
        }
        
        return new FuncionarioEntity(
            domain.getId(),
            domain.getCedula(),
            domain.getNombres(),
            domain.getApellidos(),
            domain.getCargo(),
            domain.getEstado()
        );
    }
}
