package br.edu.fatecgru.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.edu.fatecgru.model.Pergunta;
import br.edu.fatecgru.util.ConnectionFactory;

public class PerguntaDAO {
	private Connection conn;
	private PreparedStatement ps;
	private ResultSet rs;
	
	public PerguntaDAO() throws Exception{
		try {
			this.conn = ConnectionFactory.getConnection();
		} catch (Exception e) {
			throw new Exception("Erro: " + e.getMessage() + "\n");
		}
	}
	
	public List<Pergunta> obterPerguntas() throws Exception {
		
		List<Pergunta> perguntas = new ArrayList<Pergunta>();
		
		try 
		{
			String SQL = "SELECT * FROM perguntas";
			
			ps = conn.prepareStatement(SQL);
			rs = ps.executeQuery();
			
			while (rs.next())
			{
				Pergunta p = new Pergunta();
				p.setId(rs.getInt(1));
				p.setTexto(rs.getString(2));
				
				perguntas.add(p);
			}
			
			if (perguntas.isEmpty())
				throw new IllegalStateException("Erro: não há perguntas disponíveis no sistema");
			
			return perguntas;
			
		} catch (SQLException sqle) {
			throw new Exception("Erro ao obter perguntas: " + sqle.getMessage());
		}
	}
}

