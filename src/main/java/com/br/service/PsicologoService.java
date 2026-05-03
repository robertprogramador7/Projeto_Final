package com.br.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.br.entity.Paciente;
import com.br.entity.Psicologo;
import com.br.exception.custom.RecursoNaoEncontrado;
import com.br.repository.PsicologoRepository;

@Service
public class PsicologoService {

    private final PsicologoRepository repo;

    public PsicologoService(PsicologoRepository repo) {
        this.repo = repo;
    }

    public List<Psicologo> listar() {
        return repo.findAll();
    }

    public Psicologo buscar(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontrado("Psicólogo não encontrado"));
    }

    public Psicologo salvar(Psicologo psicologo) {
        return repo.save(psicologo);
    }

    public Psicologo atualizar(Long id, Psicologo p) {
        Psicologo existente = buscar(id);
        existente.setNome(p.getNome());
        existente.setCrp(p.getCrp());
        existente.setEspecialidade(p.getEspecialidade());
        return repo.save(existente);
    }

    public void deletar(Long id) {
    buscar(id); 
    repo.deleteById(id);
}
}