package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.time.LocalDate;
import javax.swing.JOptionPane;

import model.Cliente;

public class ClienteDAO {
	
	public void inserir(Cliente cliente) {
		String sql = "INSERT INTO clientes "
		        + "(nome, telefone, email, sexo, data_cadastro) VALUES (?,?,?,?,?)";
		
		try {
			Connection conexao = Conexao.conectar();
			PreparedStatement stmt = conexao.prepareStatement(sql);
			stmt.setString(1, cliente.getNome());
			stmt.setString(2, cliente.getTelefone());
			stmt.setString(3, cliente.getEmail());
			stmt.setString(4, cliente.getSexo());
			stmt.setString(5, cliente.getDataCadastro().toString());
			stmt.executeUpdate();
			
			stmt.close();
			conexao.close();
			
		}catch (SQLException e) {
		    JOptionPane.showMessageDialog(
		            null,
		            "Erro ao salvar cliente no banco de dados.",
		            "Erro",
		            JOptionPane.ERROR_MESSAGE
		        );
		    }
	}
	
	public void excluir(int id) {
		String sql = "DELETE FROM clientes WHERE id=?";
		try {
			Connection conexao = Conexao.conectar();
			PreparedStatement stmt = conexao.prepareStatement(sql);
			stmt.setInt(1, id);
			stmt.execute();
			
			stmt.close();
			conexao.close();
			
		}catch (SQLException e) {
		    JOptionPane.showMessageDialog(
		            null,
		            "Erro ao excluir cliente do banco de dados.",
		            "Erro",
		            JOptionPane.ERROR_MESSAGE
		        );
		    }
	}
	
	public ArrayList<Cliente> listar(){
		String sql = "SELECT * FROM clientes";
		ArrayList<Cliente> clientes = new ArrayList<Cliente>();
		try {
			Connection conexao = Conexao.conectar();
			PreparedStatement stmt = conexao.prepareStatement(sql);
			ResultSet resultSet = stmt.executeQuery();
			while(resultSet.next()) {
				String nome = resultSet.getString("nome");
				String telefone = resultSet.getString("telefone");
				String email = resultSet.getString("email");
				String sexo = resultSet.getString("sexo");
				int id = resultSet.getInt("id");
				String dataStr = resultSet.getString("data_cadastro");

				LocalDate dataCadastro = (dataStr != null)
				        ? LocalDate.parse(dataStr)
				        : LocalDate.now();				
				Cliente cliente = new Cliente(
				        id,
				        nome,
				        telefone,
				        email,
				        sexo,
				        dataCadastro);
				clientes.add(cliente);
			}
		}catch (SQLException e) {
		    JOptionPane.showMessageDialog(
		            null,
		            "Erro ao carregar os clientes.",
		            "Erro",
		            JOptionPane.ERROR_MESSAGE
		        );
		    }
		return clientes;
	}
	
	public void atualizar(Cliente cliente) {
		String sql = "UPDATE clientes SET nome=?, "
		        + "telefone=?, email=?, sexo=?, data_cadastro=? WHERE id=?";
		try {
			Connection conexao = Conexao.conectar();
			PreparedStatement stmt = conexao.prepareStatement(sql);
			stmt.setString(1, cliente.getNome());
			stmt.setString(2, cliente.getTelefone());
			stmt.setString(3, cliente.getEmail());
			stmt.setString(4, cliente.getSexo());
			stmt.setString(5, cliente.getDataCadastro().toString());
			stmt.setInt(6, cliente.getId());
			stmt.executeUpdate();
			stmt.close();
			conexao.close();
		}catch (SQLException e) {
		    JOptionPane.showMessageDialog(
		            null,
		            "Erro ao atualizar o cliente.",
		            "Erro",
		            JOptionPane.ERROR_MESSAGE
		        );
		    }
	}
	

public ArrayList<Cliente> buscarPorNome(String nome) {
	
	String sql = "SELECT * FROM clientes WHERE nome LIKE?";
	ArrayList<Cliente> lista = new ArrayList<>();
	
	try {
		Connection conexao = Conexao.conectar();
		PreparedStatement stmt = conexao.prepareStatement(sql);
		
		stmt.setString(1, "%" +  nome + "%");
		
		ResultSet rs = stmt.executeQuery();
		
		while (rs.next()) {
			int id = rs.getInt("id");
			String n = rs.getString("nome");
			String telefone = rs.getString("telefone");
			String email = rs.getString("email");
			String sexo = rs.getString("sexo");
			LocalDate data = LocalDate.parse(rs.getString("data_cadastro"));
			
			Cliente c = new Cliente(id, n, telefone, email, sexo, data);
			lista.add(c);
		}
		
		stmt.close();
		conexao.close();
		
	} catch (Exception e) {
		JOptionPane.showMessageDialog(null, "Erro na busca por nome");
		}
	
	return lista;
	
	}

public ArrayList<Cliente> buscarPorPeriodo(LocalDate ini, LocalDate fim) {
	
	String sql = "SELECT * FROM clientes WHERE data_cadastro BETWEEN ? AND ?";
	ArrayList<Cliente>lista = new ArrayList<>();
	
	try {
		Connection conexao = Conexao.conectar();
		PreparedStatement stmt = conexao.prepareStatement(sql);
		
		stmt.setString(1, ini.toString());
		stmt.setString(2, fim.toString());
		
		ResultSet rs = stmt.executeQuery();
		
		while (rs.next()) {
			Cliente c = new Cliente(
					rs.getInt("id"),
					rs.getString("nome"),
					rs.getString("telefone"),
					rs.getString("email"),
					rs.getString("sexo"),
					LocalDate.parse(rs.getString("data_cadastro")) 
					);
			
			lista.add(c);
		}
		
		stmt.close();
		conexao.close();		
	} catch (Exception e) {
		JOptionPane.showMessageDialog(null, "Erro ao filtrar por data"); 
		}
	
	return lista;
	
	}
}



