package com.consejojudicatura.infrastructure.rest;

import com.consejojudicatura.application.dto.CreateFuncionarioDTO;
import com.consejojudicatura.application.dto.FuncionarioDTO;
import com.consejojudicatura.application.service.FuncionarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST - Capa de interfaz
 * Expone los endpoints de la API
 */
@RestController
@RequestMapping("/api/funcionarios")
@CrossOrigin(origins = "http://localhost:4200")
public class FuncionarioController {
    
    private final FuncionarioService funcionarioService;
    
    public FuncionarioController(FuncionarioService funcionarioService) {
        this.funcionarioService = funcionarioService;
    }
    
    @PostMapping
    public ResponseEntity<FuncionarioDTO> createFuncionario(@Valid @RequestBody CreateFuncionarioDTO dto) {
        FuncionarioDTO created = funcionarioService.createFuncionario(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<FuncionarioDTO>> getAllFuncionarios() {
        List<FuncionarioDTO> funcionarios = funcionarioService.getAllFuncionarios();
        return ResponseEntity.ok(funcionarios);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<FuncionarioDTO> getFuncionarioById(@PathVariable Long id) {
        FuncionarioDTO funcionario = funcionarioService.getFuncionarioById(id);
        return ResponseEntity.ok(funcionario);
    }
    
    @GetMapping("/cedula/{cedula}")
    public ResponseEntity<FuncionarioDTO> getFuncionarioByCedula(@PathVariable String cedula) {
        FuncionarioDTO funcionario = funcionarioService.getFuncionarioByCedula(cedula);
        return ResponseEntity.ok(funcionario);
    }
    
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<FuncionarioDTO>> getFuncionariosByEstado(@PathVariable Boolean estado) {
        List<FuncionarioDTO> funcionarios = funcionarioService.getFuncionariosByEstado(estado);
        return ResponseEntity.ok(funcionarios);
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<FuncionarioDTO>> searchFuncionarios(@RequestParam String q) {
        List<FuncionarioDTO> funcionarios = funcionarioService.searchFuncionarios(q);
        return ResponseEntity.ok(funcionarios);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<FuncionarioDTO> updateFuncionario(
            @PathVariable Long id,
            @Valid @RequestBody CreateFuncionarioDTO dto) {
        FuncionarioDTO updated = funcionarioService.updateFuncionario(id, dto);
        return ResponseEntity.ok(updated);
    }
    
    @PatchMapping("/{id}/estado")
    public ResponseEntity<FuncionarioDTO> cambiarEstado(
            @PathVariable Long id,
            @RequestParam Boolean estado) {
        FuncionarioDTO updated = funcionarioService.cambiarEstado(id, estado);
        return ResponseEntity.ok(updated);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFuncionario(@PathVariable Long id) {
        funcionarioService.deleteFuncionario(id);
        return ResponseEntity.noContent().build();
    }
}
