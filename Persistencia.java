package service;

import model.Tarefa;
import java.io.*;
import java.util.List;
import java.util.ArrayList;

public class Persistencia {
    private static final String FILE_NAME = "tarefas.dat";

    public static void salvar(List<Tarefa> tarefas) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(tarefas);
        } catch (IOException e) {
            System.out.println("Erro ao salvar tarefas: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Tarefa> carregar() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (List<Tarefa>) ois.readObject();
        } catch (FileNotFoundException e) {
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erro ao carregar tarefas: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
