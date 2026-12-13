package io.github.matheusgperes.plataformaagendamentos.service;

import io.github.matheusgperes.plataformaagendamentos.dto.RecursoRequest;
import io.github.matheusgperes.plataformaagendamentos.dto.RecursoResponse;
import io.github.matheusgperes.plataformaagendamentos.exception.RecursoNaoEncontradoException;
import io.github.matheusgperes.plataformaagendamentos.model.Recurso;
import io.github.matheusgperes.plataformaagendamentos.repository.RecursoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RecursoService {

    private final RecursoRepository recursoRepository;

    public RecursoService(RecursoRepository recursoRepository) {
        this.recursoRepository = recursoRepository;
    }

    @Transactional
    public RecursoResponse criar(RecursoRequest request) {
        Recurso recurso = new Recurso(request.nome(), request.descricao());
        Recurso salvo = recursoRepository.save(recurso);
        return RecursoResponse.from(salvo);
    }

    @Transactional(readOnly = true)
    public List<RecursoResponse> listar() {
        return recursoRepository.findAll().stream()
                .map(RecursoResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public RecursoResponse buscarPorId(Long id) {
        return recursoRepository.findById(id)
                .map(RecursoResponse::from)
                .orElseThrow(() -> new RecursoNaoEncontradoException(id));
    }
}
