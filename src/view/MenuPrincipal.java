package view;

import java.util.Scanner;

import Controller.ClienteController;
import Controller.LivroController;

public class MenuPrincipal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		LivroController livroController = new LivroController();
		ClienteController clienteController = new ClienteController();

		int option = -1;

		while (option != 0) {
			System.out.println("======== MENU LIVROS ========\n");
			System.out.println("1 - Gerenciar Clientes");
			System.out.println("2 - Gerenciar Livros");
			System.out.println("0 - Sair");
			option = sc.nextInt();
			sc.nextLine();

			switch (option) {
			case 1:
				menuClientes(clienteController, sc);
				break;
			case 2:
				menuLivros(livroController, sc);
				break;
			case 0:
				System.out.println("Encerrando programa....");
				break;
			default:
				System.out.println("Opcao invalida!");
			}

		}

	}

	public static void menuClientes(ClienteController controller, Scanner sc) {
		int option = -1;
		while (option != 0) {
			System.out.println("======== MENU CLIENTES ========\n");
			System.out.println("1 - Inserir Cliente");
			System.out.println("2 - Atualizar Cliente");
			System.out.println("3 - Listar Cliente");
			System.out.println("4 - Deletar Cliente");
			System.out.println("5 - Livros Emprestados");
			System.out.println("6 - Emprestar Livro");
			System.out.println("7 - Devolver Livro");
			System.out.println("0 - Sair");
			option = sc.nextInt();
			sc.nextLine();

			switch (option) {
			case 1:
				controller.inserir();
				break;
			case 2:
				controller.atualizar();
				break;
			case 3:
				controller.listar();
				break;
			case 4:
				controller.deletar();
				break;
			case 5: controller.listarEmprestados();
				break;
			case 6: controller.emprestarLivro();
				break;
			case 7: controller.devolverLivro();
				break;
			case 0:
				System.out.println("Voltando....");
				break;
			default:
				System.out.println("Opcao Invalida!");
				break;

			}
		}
	}

	public static void menuLivros(LivroController controller, Scanner sc) {
		int option = -1;
		while (option != 0) {
			System.out.println("======== MENU LIVROS ========\n");
			System.out.println("1 - Inserir Livro");
			System.out.println("2 - Listar Livros");
			System.out.println("3 - Deletar Livros");
			System.out.println("0 - Sair");
			option = sc.nextInt();
			sc.nextLine();

			switch (option) {
			case 1:
				controller.inserir();
				break;
			case 2:
				controller.listar();
				break;
			case 3:
				controller.deletar();
				break;
			case 0:
				System.out.println("Voltando....");
				break;
			default:
				System.out.println("Opcao Invalida!");
				break;
			}
		}
	}
}
