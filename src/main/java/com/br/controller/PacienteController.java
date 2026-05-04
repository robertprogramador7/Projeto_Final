package com.br.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.br.entity.Paciente;
import com.br.response.PsicologiaResponse;
import com.br.service.PacienteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteService service;

    public PacienteController(PacienteService service) {
        this.service = service;
    }

    @GetMapping
    public List<Paciente> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PsicologiaResponse<Paciente>> buscar(@PathVariable Long id) {

        Paciente paciente = service.buscar(id);

        return ResponseEntity.ok(
            new PsicologiaResponse<>("Paciente encontrado!", paciente)
        );
    }
 @PostMapping
    public ResponseEntity<PsicologiaResponse<Paciente>> salvar(@RequestBody @Valid Paciente p) {
        Paciente salvo = service.salvar(p);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new PsicologiaResponse<>("Salvo com sucesso!", salvo));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<PsicologiaResponse<Paciente>> atualizar(@PathVariable Long id, @RequestBody Paciente p) {

        Paciente atualizado = service.atualizar(id, p);

        return ResponseEntity.ok(
            new PsicologiaResponse<>("Editado com sucesso!", atualizado)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<PsicologiaResponse<Void>> deletar(@PathVariable Long id) {

        service.deletar(id);

        return ResponseEntity.ok(
            new PsicologiaResponse<>("Deletado com sucesso!", null)
        );
    }
}