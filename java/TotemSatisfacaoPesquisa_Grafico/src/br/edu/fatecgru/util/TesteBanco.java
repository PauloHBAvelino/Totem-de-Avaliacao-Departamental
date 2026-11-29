package br.edu.fatecgru.util;

import java.sql.Connection;

public class TesteBanco {

	public static void main(String[] args) {
		
		try {
			Connection conn = ConnectionFactory.getConnection();
			System.out.println(conn);
			System.out.println("Conectado com sucesso!!!");
		} catch (Exception e){
			throw new RuntimeException("Erro: " + e.getMessage() + "\n");
		}
	}
}