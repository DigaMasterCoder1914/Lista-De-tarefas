package Base;

import java.util.ArrayList;
import java.util.Scanner;

public class Gerenciador_De_Tarefas {

	Scanner recebe = new Scanner(System.in);

	ArrayList<Tarefa> tarefas = new ArrayList<Tarefa>();

	int count;

	String nome;

	public void adicionarTarefas() {

		System.out.print("Qual nome da Tarefa?");

		nome = recebe.next();

		Tarefa novaTarefa = new Tarefa(nome, Status.N_CONCLUIDA);

		tarefas.add(novaTarefa);

	}

	public void RemoverTarefa() {

		for (int c = 0; c < tarefas.size(); c++) {

			System.out.printf(" tarefa numero %d:%s\n", c, tarefas.get(c).nome);

		}

		System.out.print("Qual número da tarefa deseja remover?");

		count = recebe.nextInt();

		tarefas.remove(count);

	}

	public void RetornaTarefas() {

		for (int c = 0; c < tarefas.size(); c++) {

			System.out.printf(" %%s\n", tarefas.get(c).nome);

		}

	}

	public void ConcluirTarefa() {

		for (int c = 0; c < tarefas.size(); c++) {

			System.out.printf(" tarefa numero %d:%s\n", c, tarefas.get(c).nome);

		}

		System.out.print("Qual número da tarefa deseja marcar como Concluida?");

		count = recebe.nextInt();

		tarefas.get(count).status = Status.CONCLUIDA;

	}

	public void TarefasConcluidas() {

		System.out.print("Essas são as tarefas concluidas!");

		for (int c = 0; c < tarefas.size(); c++) {

			if (tarefas.get(c).status == Status.CONCLUIDA) {

				System.out.printf("%s\n", tarefas.get(c).nome);

			}

		}

	}

}
