package Principal;

import br.com.SistemaGestao.Modelos.Tarefa;


import javax.swing.*;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {

    static final List<Tarefa> tarefas = new ArrayList<>();

    public static void main(String[] args) throws IOException {

        String menu = """
                1) Adicionar tarefa
                2) Listar tarefas
                3) Concluir tarefa
                4) Remover tarefa
                0) Sair
                """;

        int opcao;

        //Executa o programa enquanto a condição 0 não é colocada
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
                case 4:
                    remover();
                    break;

            }
        } while (opcao != 0);

    }

    public static void adicionar() throws IOException {
        // cria o obejto da classe tarefa e adiciona os atributos
        Tarefa itensTarefa = new Tarefa();
        itensTarefa.setId(Integer.parseInt(JOptionPane.showInputDialog("Id da Tarefa: ")));
        itensTarefa.setTitulo(JOptionPane.showInputDialog("Titulo da tarefa: "));
        itensTarefa.setDescricao(JOptionPane.showInputDialog("Descricao da tarefa: "));
        if (itensTarefa.getTitulo() != null && itensTarefa.getDescricao() != null) {
            JOptionPane.showMessageDialog(null, "Tarefa adicionada com sucesso!");
            tarefas.add(itensTarefa);

            // grava no arquivo
            try (FileWriter arquivo = new FileWriter("tarefas.txt", true)) { // <-- append = true
                arquivo.write(itensTarefa + System.lineSeparator());


            }
        }


    }

    public static void listar() {
        if (tarefas.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhuma tarefa cadastrada.");
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < tarefas.size(); i++) {
                sb.append(i).append(" - ").append(tarefas.get(i)).append("\n");
            }
            JOptionPane.showMessageDialog(null, sb.toString(),
                    "Lista de Tarefas", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public static void remover() {
        // mostra a lista
        listar();

        // Verifica se a lista está vazia
        if (tarefas.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhuma tarefa cadastrada.");
        }
        // se a lista não estiver vazia ele pede o numero da tarefa ao usuario
        else if (!tarefas.isEmpty()) {
            String input = JOptionPane.showInputDialog("Qual tarefa deseja remover?");
            int index = Integer.parseInt(input);

            // Depois
            if (index >= 0 && index < tarefas.size()) {
                tarefas.remove(index);
                JOptionPane.showMessageDialog(null, "Tarefa removida com sucesso!");
            } else  {
                JOptionPane.showMessageDialog(null, "Nenhuma tarefa cadastrada.");
            }

            
        }

    }



}