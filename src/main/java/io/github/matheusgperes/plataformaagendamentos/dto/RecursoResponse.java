package io.github.matheusgperes.plataformaagendamentos.dto;

import io.github.matheusgperes.plataformaagendamentos.model.Recurso;

import java.time.LocalDateTime;

public record RecursoResponse(
        Long id,
        String nome,
        String descricao,
        boolean ativo,
        LocalDateTime criadoEm
) {
    public static RecursoResponse from(Recurso recurso) {
        return new RecursoResponse(
                recurso.getId(),
                recurso.getNome(),
                recurso.getDescricao(),
                recurso.isAtivo(),
                recurso.getCriadoEm()
        );
    }
}
