package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


import Conexao.Conexao;
import model.Livro;

public class livroDAO {

	public void inserir(Livro livro) {
		String sql = "insert into livro (nome, autor, idade_recomendada) values (?, ?, ?)";
		try {
			Connection conexao = Conexao.getConexao();
			PreparedStatement stmt = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			stmt.setString(1, livro.getNome());
			stmt.setString(2, livro.getAutor());
			stmt.setInt(3, livro.getIdade_recomendada());
			stmt.executeUpdate();
			
			ResultSet result = stmt.getGeneratedKeys();
			
			if(result.next()) {
				livro.setId(result.getInt(1));
			}
			
			System.out.println("Livro adicionado com sucesso!");
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	public List<Livro> listarLivros() {
		String sql = "select * from livro";
		List<Livro> livros = new ArrayList<Livro>();
		try {
			Connection conexao = Conexao.getConexao();
			PreparedStatement stmt = conexao.prepareStatement(sql);
			ResultSet result = stmt.executeQuery();

			while (result.next()) {
				String nome = result.getString("nome");
				String autor = result.getString("autor");
				int idade_recomendada = result.getInt("idade_recomendada");
				int id = result.getInt("id");
				Livro l = new Livro(nome, autor, idade_recomendada);
				l.setId(id);

				livros.add(l);
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		return livros;
	}

	public void deletar(int id) {
		String sql = "delete from livro where id = ?";
		try {
			Connection conexao = Conexao.getConexao();
			PreparedStatement stmt = conexao.prepareStatement(sql);
			stmt.setInt(1, id);

			stmt.executeUpdate();

		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	public Livro buscarPorId(int id) {
		String sql = "select * from livro where id = ?";
		try {
			Connection conexao = Conexao.getConexao();
			PreparedStatement stmt = conexao.prepareStatement(sql);
			stmt.setInt(1, id);

			ResultSet result = stmt.executeQuery();

			if (result.next()) {
				Livro l = new Livro();
				l.setId(result.getInt("id"));
				l.setAutor(result.getString("autor"));
				l.setNome(result.getString("nome"));
				l.setIdade_recomendada(result.getInt("idade_recomendada"));

				return l;
			} else {
				return null;
			}

		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}
}
