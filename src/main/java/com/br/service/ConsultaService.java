package com.br.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.br.dto.ConsultaDTO;
import com.br.entity.Consulta;
import com.br.entity.Paciente;
import com.br.entity.Psicologo;
import com.br.exception.custom.RecursoNaoEncontrado;
import com.br.repository.ConsultaRepository;
import com.br.repository.PacienteRepository;
import com.br.repository.PsicologoRepository;

@Service
public class ConsultaService {

    private final ConsultaRepository repo;
    private final PacienteRepository pacienteRepository;
    private final PsicologoRepository psicologoRepository;

    public ConsultaService(ConsultaRepository repo,
                           PacienteRepository pacienteRepository,
                           PsicologoRepository psicologoRepository) {
        this.repo = repo;
        this.pacienteRepository = pacienteRepository;
        this.psicologoRepository = psicologoRepository;
    }

    public List<Consulta> listar() {
        return repo.findAll();
    }

    public Consulta buscar(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontrado("Consulta não encontrada"));
    }

    // ✅ AGORA SIM usando DTO
    public Consulta salvar(ConsultaDTO dto) {

        Paciente paciente = pacienteRepository.findById(dto.getPacienteId())
                .orElseThrow(() -> new RecursoNaoEncontrado("Paciente não encontrado"));

        Psicologo psicologo = psicologoRepository.findById(dto.getPsicologoId())
                .orElseThrow(() -> new RecursoNaoEncontrado("Psicólogo não encontrado"));

        Consulta consulta = new Consulta();
        consulta.setPaciente(paciente);
        consulta.setPsicologo(psicologo);
        consulta.setData(LocalDateTime.parse(dto.getData()));

        return repo.save(consulta);
    }

    public void deletar(Long id) {
        buscar(id);
        repo.deleteById(id);
    }
}