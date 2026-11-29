package br.edu.fatecgru.controller;

import java.sql.Connection;
import java.util.List;

import br.edu.fatecgru.model.FeedbackDepartamento;
import br.edu.fatecgru.util.ConnectionFactory;

public class TesteController {

	public static void main(String[] args) {
		try {
			Connection conn = ConnectionFactory.getConnection();
			
			FeedbackController controller = new FeedbackController();
			
			// o metodo obterListaDepartamentos é chamado, entra en um for each, percorrendo toda a lista e mostrando todos os departamentos
			List<FeedbackDepartamento> listaDep = controller.obterListaDepartamentos();

			for (FeedbackDepartamento dep : listaDep) {
			    String nomeDep = dep.getNomeDerpartamento();
			    System.out.println(nomeDep);
			}
			
			System.out.println();
			
			// o metodo obterListaPerguntas é chamado, entra en um for each, percorrendo toda a lista e mostrando todas as perguntas
			List<FeedbackDepartamento> listaPerg = controller.obterListaPerguntas();

			for (FeedbackDepartamento perg : listaPerg) {
			    String nomePerg = perg.getNomePergunta();
			    System.out.println(nomePerg);
			}
			
			System.out.println();
			
			// o metodo obterTotalPorDepartamento é chamado, entra en um for each, percorrendo toda a lista e faz a soma de todas os feedbacks por departamento
			List<FeedbackDepartamento> totaisDep = controller.obterTotalPorDepartamento();

			for (FeedbackDepartamento item : totaisDep) {
				int idDep = item.getIdDepartamento();
				int totalDep = item.getTotalDepartamento();

				System.out.println("Depto " + idDep + " -> Total: " + totalDep);
			
			}
			
			System.out.println();
			
			// o metodo obterTotalPorPerguntaENota é chamado, entra en um for each, percorrendo toda a lista e faz a soma de todas os feedbacks, perguntas e notas por departamento
			List<FeedbackDepartamento> totaisPerg = controller.obterTotalPorPerguntaENota();
			for (FeedbackDepartamento item : totaisPerg) {
				int idDep = item.getIdDepartamento();
				int idPer = item.getIdPergunta();
				int nota = item.getNota();
				int totalPer = item.getTotalPergunta();

				System.out.println("Depto: " + idDep + " | Pergunta: " + idPer + " | Nota: " + nota + " -> Total: " + totalPer);
			}
			
			
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
	}

}

