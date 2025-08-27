package model;

import java.util.List;

public class Pessoa {

	private int id;
	
	private String nome;
	
	private String senha;
	
	private List<Livro> livros;

	public Pessoa() {
		// TODO Auto-generated constructor stub
	}
	
	public Pessoa(String nome, String senha) {
		this.nome = nome;
		this.senha = senha;
	}
	

	public Pessoa(String nome) {
		this.nome = nome;
	}

	public List<Livro> getLivros() {
		return livros;
	}


	public void setLivros(List<Livro> livros) {
		this.livros = livros;
	}


	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}
	
	public String toString() {
		return "Nome: " + nome +
				"\nID: " + id;
	}
}
