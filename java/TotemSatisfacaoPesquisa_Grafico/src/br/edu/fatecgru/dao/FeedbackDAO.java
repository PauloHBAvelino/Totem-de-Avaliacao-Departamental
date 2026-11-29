package br.edu.fatecgru.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.edu.fatecgru.model.FeedbackDepartamento;
import br.edu.fatecgru.util.ConnectionFactory;

public class FeedbackDAO {
		
	private Connection conn;
	
	public FeedbackDAO() throws Exception{
		try {
			this.conn = ConnectionFactory.getConnection();
		} catch (Exception e) {
			throw new Exception("Erro: " + e.getMessage() + "\n");
		}
	}
	
	// soma o total de pessoas que avaliaram no TotemSatisfacaoPesquisa
	public List<FeedbackDepartamento> somaTotalporDepartamento() throws Exception{
		PreparedStatement ps = null;
	    ResultSet rs = null;
		
	    List<FeedbackDepartamento> totaldoDepartamento = new ArrayList<>();
	    
	    try {
			
			String SQL = "SELECT ID_Dep, COUNT(ID_Dep) AS Total FROM feedback_departamentos GROUP BY ID_Dep";
			
			ps = conn.prepareStatement(SQL);
			rs = ps.executeQuery();			
			
			while(rs.next()) {
				FeedbackDepartamento f = new FeedbackDepartamento();
				f.setIdDepartamento(rs.getInt(1));
				f.setTotalDepartamento(rs.getInt(2));
				totaldoDepartamento.add(f);
			}
			
		} catch (SQLException e) {
			throw new RuntimeException(e.getMessage());
		} finally {
			ConnectionFactory.closeConnection(null, ps, rs);
		}
	    
	    return totaldoDepartamento;
	}
			
	// esse metodo calcula o total de notas avaliadas de todos os departamentos e todas as perguntas
	public List<FeedbackDepartamento> somaTotaldaPergunta() throws Exception{
		
		PreparedStatement ps = null;
	    ResultSet rs = null;

	    List<FeedbackDepartamento> totaldaPergunta = new ArrayList<>();
	    
		try {
		    
			String SQL = "SELECT ID_Dep, ID_Pergunta, Nota, COUNT(*) AS Total FROM feedback_departamentos GROUP BY ID_Dep, ID_Pergunta, Nota";
			
			ps = conn.prepareStatement(SQL);
			rs = ps.executeQuery();			
			
			while(rs.next()) {
				FeedbackDepartamento f = new FeedbackDepartamento();
				f.setIdDepartamento(rs.getInt(1));
				f.setIdPergunta(rs.getInt(2));
				f.setNota(rs.getInt(3));
				f.setTotalPergunta(rs.getInt(4));
				totaldaPergunta.add(f);
			}
			
		} catch (SQLException e) {
			throw new RuntimeException(e.getMessage());
		} finally {
			ConnectionFactory.closeConnection(null, ps, rs);
		}
		
		return totaldaPergunta;
	}
	
	// busca todas as perguntas do banco de dados
	public List<FeedbackDepartamento> buscarPergunta() throws Exception{
		
		PreparedStatement ps = null;
	    ResultSet rs = null;

	    List<FeedbackDepartamento> nomePergunta = new ArrayList<>();
	    
		try {
			
			String SQL = "SELECT ID, TextoPergunta AS Total FROM perguntas";
			
			ps = conn.prepareStatement(SQL);
			rs = ps.executeQuery();			
			
			while(rs.next()) {
				FeedbackDepartamento f = new FeedbackDepartamento();
				f.setIdPergunta(rs.getInt(1));
				f.setNomePergunta(rs.getString(2));
				nomePergunta.add(f);
			}

		} catch (SQLException e) {
			throw new RuntimeException(e.getMessage());
		} finally {
			ConnectionFactory.closeConnection(null, ps, rs);
		}
		
		return nomePergunta;
	}
	
	// busca o nome de todos os departamentos
	public List<FeedbackDepartamento> buscarDepartamento() throws Exception {
		
		PreparedStatement ps = null;
	    ResultSet rs = null;
		
	    List<FeedbackDepartamento> nomeDepartamento = new ArrayList<>();
	    
		try {
			
			String SQL = "SELECT ID, Nome AS Total FROM departamentos";
						
			ps = conn.prepareStatement(SQL);
			rs = ps.executeQuery();			
			
			while(rs.next()) {
				FeedbackDepartamento f = new FeedbackDepartamento();
				f.setIdDepartamento(rs.getInt(1));
				f.setNomeDerpartamento(rs.getString(2));
				nomeDepartamento.add(f);
			}
		
		} catch (SQLException e) {
			throw new RuntimeException(e.getMessage());
		} finally {
			ConnectionFactory.closeConnection(null, ps, rs);
		}
		
		return nomeDepartamento;
	}
}

