import service.GerenciadorTarefas;
import model.Categoria;
import model.Prioridade;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GerenciadorTarefas gerenciador = new GerenciadorTarefas();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== GERENCIADOR DE TAREFAS ===");
            System.out.println("1 - Adicionar tarefa");
            System.out.println("2 - Listar tarefas");
            System.out.println("3 - Concluir tarefa");
            System.out.println("4 - Remover tarefa");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            int opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Título: ");
                    String titulo = sc.nextLine();
                    System.out.print("Descrição: ");
                    String descricao = sc.nextLine();

                    String prazo;
                    while (true) {
                        System.out.print("Prazo (AAAA-MM-DD ou AAAA/MM/DD): ");
                        prazo = sc.nextLine();
                        if (prazo.matches("\\d{4}[-/]\\d{2}[-/]\\d{2}")) break;
                        System.out.println("Formato inválido! Tente novamente.");
                    }

                    Categoria categoria;
                    while (true) {
                        System.out.println("Categorias: TRABALHO, ESTUDOS, PESSOAL, OUTROS");
                        System.out.print("Escolha: ");
                        try {
                            categoria = Categoria.valueOf(sc.nextLine().toUpperCase());
                            break;
                        } catch (IllegalArgumentException e) {
                            System.out.println("Categoria inválida! Tente novamente.");
                        }
                    }

                    Prioridade prioridade;
                    while (true) {
                        System.out.println("Prioridade: BAIXA, MEDIA, ALTA");
                        System.out.print("Escolha: ");
                        try {
                            prioridade = Prioridade.valueOf(sc.nextLine().toUpperCase());
                            break;
                        } catch (IllegalArgumentException e) {
                            System.out.println("Prioridade inválida! Tente novamente.");
                        }
                    }

                    gerenciador.adicionar(titulo, descricao, prazo, categoria, prioridade);
                    System.out.println("Tarefa adicionada com sucesso!");
                }
                case 2 -> gerenciador.listar();
                case 3 -> {
                    System.out.print("ID da tarefa para concluir: ");
                    int id = sc.nextInt();
                    gerenciador.concluir(id);
                }
                case 4 -> {
                    System.out.print("ID da tarefa para remover: ");
                    int id = sc.nextInt();
                    gerenciador.remover(id);
                }
                case 0 -> {
                    System.out.println("Saindo...");
                    return;
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }
}
