package Base;

import java.util.Scanner;

public class Menu {

	Scanner recebe = new Scanner(System.in);

	int RESPOSTA;

	Gerenciador_De_Tarefas d = new Gerenciador_De_Tarefas();

	String RespostaLoop;

	boolean continua = false;

	public void RodaMenu() {

		System.out.print("Bem vindo ao gerenciador de tarefas 1.0!\n");
		System.out.print("Aqui voce pode inserir o numero ao lado da operação e" + ":\nAdicionar uma tarefa(1)\n"
				+ "Marcar uma tarefa como concluida(2)" + "\nRemover uma tarefa(3)\n" + "Exibir todas as tarefas(4)\n"
				+ "Exibir tarefas concluidas(5)\n" + "Digitar qualquer outro número para encerrar o programa!\n");

		do {

			System.out.print("\nO que deseja fazer?");
			RESPOSTA = recebe.nextInt();

			switch (RESPOSTA) {
			case 1:
				d.adicionarTarefas();
				break;
			case 2:
				d.ConcluirTarefa();
				break;
			case 3:
				d.RemoverTarefa();
				break;
			case 4:
				d.RetornaTarefas();
				break;
			case 5:
				d.TarefasConcluidas();
				break;
			default:
				System.out.print("fim do programa!");
				System.exit(1);

			}

			System.out.print("\nDeseja realizar mais alguma operação?");

			RespostaLoop = recebe.next();

			if (RespostaLoop.equalsIgnoreCase("SIM")) {

				continua = true;

			} else {

				continua = false;

			}

		} while (continua == true);

	}
}
