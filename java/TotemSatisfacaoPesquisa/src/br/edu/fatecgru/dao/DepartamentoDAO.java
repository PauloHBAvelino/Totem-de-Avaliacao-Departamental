package br.edu.fatecgru.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import br.edu.fatecgru.model.Departamento;
import br.edu.fatecgru.util.ConnectionFactory;

public class DepartamentoDAO {
	private Connection conn;
	private PreparedStatement ps;
	private ResultSet rs;
	
	public DepartamentoDAO() throws Exception {
		try {
			this.conn = ConnectionFactory.getConnection();
		} catch (Exception e) {
			throw new Exception("Erro: " + e.getMessage() + "\n");
		}
	}
	
	public Departamento procurarDepartamento(int id) throws Exception {
		
		Departamento d = new Departamento();
		
		try 
		{
			String SQL = "SELECT * FROM departamentos WHERE ID = ?";
			
			ps = conn.prepareStatement(SQL);
			ps.setInt(1, id);
			rs = ps.executeQuery();
			
			if (rs.next())
			{
				d.setId(rs.getInt(1));
				d.setNomeDepartamento(rs.getString(2));
				return d;
			}
			
			return null;
			
		} catch (SQLException sqle) {
			throw new Exception("Erro ao obter departamentos: " + sqle.getMessage());
		}
	}
}

