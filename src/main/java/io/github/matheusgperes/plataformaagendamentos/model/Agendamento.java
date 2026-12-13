package io.github.matheusgperes.plataformaagendamentos.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "agendamento")
public class Agendamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "recurso_id")
    private Recurso recurso;

    @Column(nullable = false, length = 100)
    private String clienteNome;

    @Column(nullable = false, length = 150)
    private String clienteEmail;

    @Column(nullable = false)
    private LocalDateTime inicio;

    @Column(nullable = false)
    private LocalDateTime fim;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatusAgendamento status;

    @Column(nullable = false, updatable = false)
    private LocalDateTime criadoEm;

    protected Agendamento() {
        // exigido pelo JPA
    }

    public Agendamento(Recurso recurso, String clienteNome, String clienteEmail,
                       LocalDateTime inicio, LocalDateTime fim) {
        this.recurso = recurso;
        this.clienteNome = clienteNome;
        this.clienteEmail = clienteEmail;
        this.inicio = inicio;
        this.fim = fim;
        this.status = StatusAgendamento.AGENDADO;
        this.criadoEm = LocalDateTime.now();
    }

    public void cancelar() {
        if (status != StatusAgendamento.AGENDADO) {
            throw new IllegalStateException("Só é possível cancelar um agendamento com status AGENDADO");
        }
        this.status = StatusAgendamento.CANCELADO;
    }

    public Long getId() {
        return id;
    }

    public Recurso getRecurso() {
        return recurso;
    }

    public String getClienteNome() {
        return clienteNome;
    }

    public String getClienteEmail() {
        return clienteEmail;
    }

    public LocalDateTime getInicio() {
        return inicio;
    }

    public LocalDateTime getFim() {
        return fim;
    }

    public StatusAgendamento getStatus() {
        return status;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }
}