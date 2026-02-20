package com.consejojudicatura.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * DTO para crear y actualizar Funcionarios con validaciones
 */
public class CreateFuncionarioDTO {
    
    @NotBlank(message = "La cédula es requerida")
    @Size(min = 10, max = 10, message = "La cédula debe tener exactamente 10 caracteres")
    private String cedula;
    
    @NotBlank(message = "Los nombres son requeridos")
    @Size(max = 150, message = "Los nombres no deben exceder 150 caracteres")
    private String nombres;
    
    @NotBlank(message = "Los apellidos son requeridos")
    @Size(max = 150, message = "Los apellidos no deben exceder 150 caracteres")
    private String apellidos;
    
    @NotBlank(message = "El cargo es requerido")
    @Size(max = 100, message = "El cargo no debe exceder 100 caracteres")
    private String cargo;
    
    @NotNull(message = "El estado es requerido")
    private Boolean estado;
    
    public CreateFuncionarioDTO() {
    }
    
    public CreateFuncionarioDTO(String cedula, String nombres, String apellidos, 
                               String cargo, Boolean estado) {
        this.cedula = cedula;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.cargo = cargo;
        this.estado = estado;
    }
    
    // Getters y Setters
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
