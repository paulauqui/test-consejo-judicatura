package com.consejojudicatura.domain.model;

/**
 * Modelo de dominio puro - Sin anotaciones de persistencia
 * Representa la entidad Funcionario en el contexto del negocio
 */
public class Funcionario {
    
    private Long id;
    private String cedula;
    private String nombres;
    private String apellidos;
    private String cargo;
    private Boolean estado;
    
    // Constructor vacío
    public Funcionario() {
    }
    
    // Constructor completo
    public Funcionario(Long id, String cedula, String nombres, String apellidos, String cargo, Boolean estado) {
        this.id = id;
        this.cedula = cedula;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.cargo = cargo;
        this.estado = estado;
    }
    
    // Constructor sin ID (para creación)
    public Funcionario(String cedula, String nombres, String apellidos, String cargo, Boolean estado) {
        this.cedula = cedula;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.cargo = cargo;
        this.estado = estado;
    }
    
    // Métodos de negocio
    public void activar() {
        this.estado = true;
    }
    
    public void desactivar() {
        this.estado = false;
    }
    
    public boolean isActivo() {
        return this.estado != null && this.estado;
    }
    
    public String getNombreCompleto() {
        return this.nombres + " " + this.apellidos;
    }
    
    // Validaciones de dominio
    public void validar() {
        if (cedula == null || cedula.length() != 10) {
            throw new IllegalArgumentException("La cédula debe tener exactamente 10 caracteres");
        }
        if (nombres == null || nombres.trim().isEmpty() || nombres.length() > 150) {
            throw new IllegalArgumentException("Los nombres son requeridos y no deben exceder 150 caracteres");
        }
        if (apellidos == null || apellidos.trim().isEmpty() || apellidos.length() > 150) {
            throw new IllegalArgumentException("Los apellidos son requeridos y no deben exceder 150 caracteres");
        }
        if (cargo == null || cargo.trim().isEmpty() || cargo.length() > 100) {
            throw new IllegalArgumentException("El cargo es requerido y no debe exceder 100 caracteres");
        }
        if (estado == null) {
            throw new IllegalArgumentException("El estado es requerido");
        }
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
