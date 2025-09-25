package Principal;

import br.com.SistemaGestao.Modelos.Tarefa;


import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    static Tarefa itensTarefa = new Tarefa();
    static final List<Tarefa> tarefas = new ArrayList<>();

    public static void main(String[] args) {
        final String FILE_NAME = "tarefas.txt";

        String menu = """
                1) Adicionar tarefa
                2) Listar tarefas
                3) Concluir tarefa
                4) Remover tarefa
                0) Sair
                """;

        int opcao;
        do {
            opcao = Integer.parseInt(JOptionPane.showInputDialog(null, menu,
                    "Gerenciador de tarefas", JOptionPane.QUESTION_MESSAGE));
            switch (opcao) {
                case 1:
                    adicionar();
                    break;
                case 2:
                    listar();
                    break;

            }
        } while (opcao != 0);

    }

    public static void adicionar(){
        itensTarefa.setId(Integer.parseInt(JOptionPane.showInputDialog("Id da Tarefa: ")));
        itensTarefa.setTitulo(JOptionPane.showInputDialog("Titulo da tarefa: "));
        itensTarefa.setDescricao(JOptionPane.showInputDialog("Descricao da tarefa: "));
        if (itensTarefa.getTitulo() != null && itensTarefa.getDescricao() != null){
            JOptionPane.showMessageDialog(null, "Tarefa adicionada com sucesso!");
            tarefas.add(new Tarefa());
        }



    }

    public static void listar() {
        if (tarefas.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhuma tarefa cadastrada.");
        } else {
            StringBuilder sb = new StringBuilder();
            for (Tarefa t : tarefas) sb.append(t).append("\n");
            JOptionPane.showMessageDialog(null, sb.toString(),
                    "Lista de Tarefas", JOptionPane.INFORMATION_MESSAGE);
        }
    }



}