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
import com.br.entity.Psicologo;
import com.br.response.PsicologiaResponse;
import com.br.service.PsicologoService;

@RestController
@RequestMapping("/psicologos")
public class PsicologoController {

    private final PsicologoService service;

    public PsicologoController(PsicologoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Psicologo> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PsicologiaResponse<Psicologo>> buscar(@PathVariable Long id) {

        Psicologo psicologo = service.buscar(id);

        return ResponseEntity.ok(
            new PsicologiaResponse<>("Psicologo encontrado!", psicologo)
        );
    }

    @PostMapping
    public ResponseEntity<PsicologiaResponse<Psicologo>> salvar(@RequestBody Psicologo p) {
        Psicologo salvo = service.salvar(p);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new PsicologiaResponse<>("Salvo com sucesso!", salvo));
    }
    @PutMapping("/{id}")
    public ResponseEntity<PsicologiaResponse<Psicologo>> atualizar(@PathVariable Long id, @RequestBody Psicologo p) {

        Psicologo atualizado = service.atualizar(id, p);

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