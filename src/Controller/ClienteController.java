package Controller;

import java.util.List;
import java.util.Scanner;

import DAO.ClienteDAO;
import DAO.livroDAO;
import model.Livro;
import model.Pessoa;

public class ClienteController {

	Scanner sc = new Scanner(System.in);
	ClienteDAO dao = new ClienteDAO();
	livroDAO livroDao = new livroDAO();
	
	public void inserir() {
		System.out.print("Digite seu nome: ");
		String nome = sc.nextLine();
		System.out.print("Digite sua senha: ");
		String senha = sc.next();
		Pessoa p = new Pessoa(nome, senha);
		dao.inserir(p);
	}
	
	public void listar() {
		List<Pessoa> pessoas = dao.listarClientes();
		for(Pessoa p : pessoas) {
			System.out.println(p);
		}
	}
	
	public void atualizar() {
		System.out.print("Digite o novo nome: ");
		String nome = sc.nextLine();
		System.out.print("Digite a nova senha: ");
		String senha = sc.next();
		Pessoa p = new Pessoa(nome, senha);
		System.out.print("Digite o id para atualizacao: ");
		int id = sc.nextInt();
		dao.atualizar(p, id);
	}
	
	public void deletar() {
		System.out.print("Digite o id a ser deletado: ");
		int id = sc.nextInt();
		dao.deletar(id);
	}
	
	public void emprestarLivro() {
		System.out.println("Digite o id do cliente: ");
		int idCliente = sc.nextInt();
		System.out.println("Digite o id do livro: ");
		int idLivro = sc.nextInt();
		
		Livro l = livroDao.buscarPorId(idLivro);
		Pessoa p = dao.buscarPorId(idCliente);

		dao.emprestarLivro(p, l);
	}
	
	public void devolverLivro() {
		System.out.println("Digite o id da pessoa: ");
		int id = sc.nextInt();
		sc.nextLine();
		Pessoa p = dao.buscarPorId(id);
		System.out.println("Digite sua senha: ");
		String senha = sc.nextLine();
		if (senha.equalsIgnoreCase(p.getSenha())) {
			System.out.println("Digite o id do livro que voce deseja devolver: ");
			int idLivro = sc.nextInt();
			Livro l = livroDao.buscarPorId(idLivro);
			dao.devolverLivro(p, l);
		} else {
			System.out.println(p.getSenha());
			System.out.println("Senha incorreta, tente novamente!");
		}
	}
	
	public void listarEmprestados() {
		System.out.println("Digite o ID do cliente: ");
		int id = sc.nextInt();
		Pessoa p = dao.buscarPorId(id);
		dao.livrosEmprestados(p);
	}
	
}
