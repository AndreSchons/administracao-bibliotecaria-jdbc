package model;

public class Livro {

	private int id;

	private String nome;

	private String autor;

	private int idade_recomendada;

	private Pessoa pessoa;
	
	private boolean dipsonivel;

	public Livro(String nome, String autor, int idade_recomendada) {
		this.nome = nome;
		this.autor = autor;
		this.idade_recomendada = idade_recomendada;
	}

	public Livro() {
		// TODO Auto-generated constructor stub
	}
	
	public Pessoa getPessoa() {
		return pessoa;
	}

	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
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

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public int getIdade_recomendada() {
		return idade_recomendada;
	}

	public void setIdade_recomendada(int idade_recomendada) {
		this.idade_recomendada = idade_recomendada;
	}
	
	

	public boolean isDipsonivel() {
		return dipsonivel;
	}

	public void setDipsonivel(boolean dipsonivel) {
		this.dipsonivel = dipsonivel;
	}

	public String toString() {
		return "ID: " + getId() + "\nTitulo: " + nome + "\nAutor: " + autor + "\nIdade Recomendada: " + idade_recomendada + "\n";
	}
}
