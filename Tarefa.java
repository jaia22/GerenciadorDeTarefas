package model;

import java.io.Serializable;
import java.time.LocalDate;

public class Tarefa implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String titulo;
    private String descricao;
    private LocalDate prazo;
    private boolean concluida;
    private Categoria categoria;
    private Prioridade prioridade;

    public Tarefa(int id, String titulo, String descricao, LocalDate prazo,
                  Categoria categoria, Prioridade prioridade) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.prazo = prazo;
        this.categoria = categoria;
        this.prioridade = prioridade;
        this.concluida = false;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getDescricao() { return descricao; }
    public LocalDate getPrazo() { return prazo; }
    public boolean isConcluida() { return concluida; }
    public Categoria getCategoria() { return categoria; }
    public Prioridade getPrioridade() { return prioridade; }

    public void concluir() { this.concluida = true; }

    @Override
    public String toString() {
        return String.format(
                "[%d] %s (Prazo: %s | Categoria: %s | Prioridade: %s) - %s",
                id, titulo, prazo, categoria, prioridade,
                (concluida ? "Concluída ✅" : "Pendente ⏳")
        );
    }
}
