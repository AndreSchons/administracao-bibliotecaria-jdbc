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
import model.Pessoa;

public class ClienteDAO {

	public void inserir(Pessoa pessoa) {
		String sql = "insert into cliente (nome, senha) values (?, ?)";
		try {
			Connection conexao = Conexao.getConexao();
			PreparedStatement stmt = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			stmt.setString(1, pessoa.getNome());
			stmt.setString(2, pessoa.getSenha());
			stmt.executeUpdate();

			ResultSet result = stmt.getGeneratedKeys();
			if(result.next()) {
				pessoa.setId(result.getInt(1));
			}
			
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	public List<Pessoa> listarClientes() {
		String sql = "select * from cliente";
		List<Pessoa> pessoas = new ArrayList<Pessoa>();
		try {
			Connection conexao = Conexao.getConexao();
			Statement stmt = conexao.createStatement();
			ResultSet result = stmt.executeQuery(sql);

			while (result.next()) {
				String nome = result.getString("nome");
				int id = result.getInt("id");
				Pessoa p = new Pessoa(nome);
				p.setId(id);

				pessoas.add(p);
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
		return pessoas;
	}

	public void atualizar(Pessoa pessoa, int id) {
		String sql = "update cliente set nome = ?, senha = ? where id = ?";
		try {
			Connection conexao = Conexao.getConexao();
			PreparedStatement stmt = conexao.prepareStatement(sql);
			stmt.setString(1, pessoa.getNome());
			stmt.setString(2, pessoa.getSenha());
			stmt.setInt(3, id);

			stmt.executeUpdate();

		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	public void deletar(int id) {
		String sql = "delete from cliente where id = ?";
		try {
			Connection conexao = Conexao.getConexao();
			PreparedStatement stmt = conexao.prepareStatement(sql);
			stmt.setInt(1, id);
			int counter = stmt.executeUpdate();

			System.out.println("rows affected = " + counter);
		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	public void emprestarLivro(Pessoa cliente, Livro livro) {
		String sql = "update livro set cliente_id = ?, disponivel = ? where id = ?";
		try {
			Connection conexao = Conexao.getConexao();
			PreparedStatement stmt = conexao.prepareStatement(sql);
			if(verificarDisponibilidade(livro)) {
				stmt.setInt(1, cliente.getId());
				stmt.setBoolean(2, false);
				stmt.setInt(3, livro.getId());
				stmt.executeUpdate();				
			} else {
				System.out.println("Livro ja emprestado!");
			}
		} catch (SQLException e) {
			throw new RuntimeException(e);
		} 
	}
	
	public void devolverLivro(Pessoa cliente, Livro livro) {
		String sql = "update livro set cliente_id = null, disponivel = true where id = ?";
		try {
			Connection conexao = Conexao.getConexao();
			PreparedStatement stmt = conexao.prepareStatement(sql);
			stmt.setInt(1, livro.getId());
			stmt.executeUpdate();
			livro.setDipsonivel(true);
		}catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}

	public Pessoa buscarPorId(int id) {
		String sql = "select * from cliente where id = ?";
		try {
			Connection conexao = Conexao.getConexao();
			PreparedStatement stmt = conexao.prepareStatement(sql);
			stmt.setInt(1, id);
			ResultSet result = stmt.executeQuery();

			if (result.next()) {
				Pessoa p = new Pessoa();
				p.setId(result.getInt("id"));
				p.setNome(result.getString("nome"));
				p.setSenha(result.getString("senha"));

				return p;
			} else {
				return null;
			}

		} catch (SQLException e) {
			throw new RuntimeException(e);
		}
	}
	
	public void livrosEmprestados(Pessoa cliente) {
		String sql = """
				select livro.nome
				from livro
				join cliente
				on livro.cliente_id = cliente.id
				where cliente.id = ?
				""";
		try {
			Connection conexao = Conexao.getConexao();
			PreparedStatement stmt = conexao.prepareStatement(sql);
			stmt.setInt(1, cliente.getId());
			ResultSet result = stmt.executeQuery();
			
			System.out.println("Livros Emprestados para " + cliente.getNome() + ": ");
			while(result.next()) {
				String nomeLivro = result.getString("livro.nome");
				System.out.println("- " + nomeLivro);
			}
			
			
		} catch (SQLException e) {
			throw new RuntimeException(e);			
		}
	}
	
	public boolean verificarDisponibilidade(Livro livro) {
		 String sql = "select disponivel from livro where id = ?";
		 try {			 
			 Connection conexao = Conexao.getConexao();
			 PreparedStatement stmt = conexao.prepareStatement(sql);
			 stmt.setInt(1, livro.getId());
			 ResultSet result = stmt.executeQuery();
			 
			 if(result.next() && result.getBoolean(1)) {
				 return true;
			 } else {
				 return false;
			 }	
		 }catch (SQLException e) {
			 throw new RuntimeException(e);
		}
	}
}
