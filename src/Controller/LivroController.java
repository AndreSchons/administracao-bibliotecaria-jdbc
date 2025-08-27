package Controller;

import java.util.List;
import java.util.Scanner;

import DAO.livroDAO;
import model.Livro;

public class LivroController {

	Scanner sc = new Scanner(System.in);
	livroDAO dao = new livroDAO();
	
	public void inserir() {
		System.out.print("Digite o nome do livro: ");
		String nome = sc.nextLine();
		System.out.print("Digite o autor: ");
		String autor = sc.nextLine();
		System.out.print("Digite a idade recomendada: ");
		int idade_recomendada = sc.nextInt();
		sc.nextLine();
		Livro l = new Livro(nome, autor, idade_recomendada);
		dao.inserir(l);
	}
	
	public void listar() {
		List<Livro> livros = dao.listarLivros();
		for(Livro l : livros) {
			System.out.println(l);
		}
	}
	
	public void deletar() {
		System.out.print("Digite o id a ser deletado: ");
		int id = sc.nextInt();
		dao.deletar(id);
	}
}
