package io.github.matheusgperes.plataformaagendamentos.controller;

import io.github.matheusgperes.plataformaagendamentos.dto.RecursoRequest;
import io.github.matheusgperes.plataformaagendamentos.dto.RecursoResponse;
import io.github.matheusgperes.plataformaagendamentos.service.RecursoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/recursos")
public class RecursoController {

    private final RecursoService recursoService;

    public RecursoController(RecursoService recursoService) {
        this.recursoService = recursoService;
    }

    @PostMapping
    public ResponseEntity<RecursoResponse> criar(@RequestBody @Valid RecursoRequest request, UriComponentsBuilder uriBuilder) {
        RecursoResponse criado = recursoService.criar(request);
        URI location = uriBuilder.path("/recursos/{id}").buildAndExpand(criado.id()).toUri();
        return ResponseEntity.created(location).body(criado);
    }

    @GetMapping
    public List<RecursoResponse> listar() {
        return recursoService.listar();
    }

    @GetMapping("/{id}")
    public RecursoResponse buscarPorId(@PathVariable Long id) {
        return recursoService.buscarPorId(id);
    }
}
