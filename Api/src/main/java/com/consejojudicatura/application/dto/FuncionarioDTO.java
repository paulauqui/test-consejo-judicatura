package com.consejojudicatura.application.dto;

/**
 * DTO para transferir datos de Funcionario
 */
public class FuncionarioDTO {
    
    private Long id;
    private String cedula;
    private String nombres;
    private String apellidos;
    private String cargo;
    private Boolean estado;
    private String nombreCompleto;
    
    public FuncionarioDTO() {
    }
    
    public FuncionarioDTO(Long id, String cedula, String nombres, String apellidos, 
                          String cargo, Boolean estado) {
        this.id = id;
        this.cedula = cedula;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.cargo = cargo;
        this.estado = estado;
        this.nombreCompleto = nombres + " " + apellidos;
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
    
    public String getNombreCompleto() {
        return nombreCompleto;
    }
    
    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }
}
