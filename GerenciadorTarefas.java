package service;

import model.Tarefa;
import model.Categoria;
import model.Prioridade;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class GerenciadorTarefas {
    private List<Tarefa> tarefas;
    private int proximoId = 1;

    public GerenciadorTarefas() {
        this.tarefas = Persistencia.carregar();
        if (!tarefas.isEmpty()) {
            proximoId = tarefas.get(tarefas.size() - 1).getId() + 1;
        }
    }

    public void adicionar(String titulo, String descricao, String prazo,
                          Categoria categoria, Prioridade prioridade) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("[yyyy-MM-dd][yyyy/MM/dd]");
        LocalDate data = LocalDate.parse(prazo, formatter);

        Tarefa tarefa = new Tarefa(proximoId++, titulo, descricao, data, categoria, prioridade);
        tarefas.add(tarefa);
        Persistencia.salvar(tarefas);
    }

    public void listar() {
        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa encontrada.");
            return;
        }
        for (Tarefa t : tarefas) {
            System.out.println(t);
        }
    }

    public void concluir(int id) {
        for (Tarefa t : tarefas) {
            if (t.getId() == id) {
                t.concluir();
                System.out.println("Tarefa concluída com sucesso!");
                Persistencia.salvar(tarefas);
                return;
            }
        }
        System.out.println("Tarefa não encontrada.");
    }

    public void remover(int id) {
        tarefas.removeIf(t -> t.getId() == id);
        System.out.println("Se existia, a tarefa foi removida.");
        Persistencia.salvar(tarefas);
    }
}
