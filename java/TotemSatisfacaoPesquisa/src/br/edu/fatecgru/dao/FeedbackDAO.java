package br.edu.fatecgru.dao;

import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import br.edu.fatecgru.model.FeedbackDepartamento;
import br.edu.fatecgru.util.ConnectionFactory;

public class FeedbackDAO {
	private Connection conn;
	private PreparedStatement ps;
	
	public FeedbackDAO() throws Exception{
		try {
			this.conn = ConnectionFactory.getConnection();
		} catch (Exception e) {
			throw new Exception("Erro: " + e.getMessage() + "\n");
		}
	}
	
	public void salvar(List<FeedbackDepartamento> feedbacks) throws Exception {
		
		if (feedbacks == null)
			throw new IllegalArgumentException("Erro: feedbacks não podem ser nulos");
		
		try 
		{
			String SQL = "INSERT INTO feedback_departamentos (ID_Dep, ID_Pergunta, Nota, Data_Resposta) VALUES (?, ?, ?, ?)";
			
			ps = conn.prepareStatement(SQL);
			
			for (FeedbackDepartamento f : feedbacks)
			{
				ps.setInt(1, f.getIdDepartamento());
				ps.setInt(2, f.getIdPergunta());
				ps.setInt(3, f.getNota());
				ps.setDate(4, java.sql.Date.valueOf(f.getDataResposta()));
				ps.executeUpdate();
			}
			
		} catch (SQLException sqle) {
			throw new Exception("Erro ao inserir feedback: " + sqle.getMessage());
		} 
		
		ConnectionFactory.closeConnection(conn, ps);
	}
}
