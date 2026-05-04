package com.br.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.br.dto.ConsultaDTO;
import com.br.entity.Consulta;
import com.br.response.PsicologiaResponse;
import com.br.service.ConsultaService;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/consultas")
public class ConsultaController {

    private final ConsultaService service;

    public ConsultaController(ConsultaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Consulta> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Consulta buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public ResponseEntity<PsicologiaResponse<Consulta>> salvar(@RequestBody ConsultaDTO dto) {

        Consulta consulta = service.salvar(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new PsicologiaResponse<>("Consulta criada!", consulta));
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}