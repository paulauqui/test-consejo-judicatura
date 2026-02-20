package com.consejojudicatura.infrastructure.persistence.entity;

import jakarta.persistence.*;

/**
 * Entidad de persistencia JPA - Capa de infraestructura
 * Separada del modelo de dominio para mantener DDD puro
 */
@Entity
@Table(name = "funcionarios")
public class FuncionarioEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true, length = 10)
    private String cedula;
    
    @Column(nullable = false, length = 150)
    private String nombres;
    
    @Column(nullable = false, length = 150)
    private String apellidos;
    
    @Column(nullable = false, length = 100)
    private String cargo;
    
    @Column(nullable = false)
    private Boolean estado;
    
    public FuncionarioEntity() {
    }
    
    public FuncionarioEntity(Long id, String cedula, String nombres, String apellidos, 
                            String cargo, Boolean estado) {
        this.id = id;
        this.cedula = cedula;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.cargo = cargo;
        this.estado = estado;
    }
    
    // Getters y Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getCedula() {
        return cedula;
    }
    
    public void setCedula(String cedula) {
        this.cedula = cedula;
    }
    
    public String getNombres() {
        return nombres;
    }
    
    public void setNombres(String nombres) {
        this.nombres = nombres;
    }
    
    public String getApellidos() {
        return apellidos;
    }
    
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
    
    public String getCargo() {
        return cargo;
    }
    
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
    
    public Boolean getEstado() {
        return estado;
    }
    
    public void setEstado(Boolean estado) {
        this.estado = estado;
    }
}
