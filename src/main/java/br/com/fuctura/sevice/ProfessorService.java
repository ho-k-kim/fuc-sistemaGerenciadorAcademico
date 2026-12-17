package br.com.fuctura.sevice;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import br.com.fuctura.dao.ProfessorDAO;
import br.com.fuctura.entity.Professor;

public class ProfessorService {

	private final ProfessorDAO dao = new ProfessorDAO();
	private final Scanner entradaDeDados = new Scanner(System.in);

	public void save() {
		try {
			Professor professor = entradaDeDadosProfessorCadastro();
			dao.persist(professor);
		} catch (SQLException e) {
			System.out.println("Erro ao salvar professor (verifique se a matrícula já existe): " + e.getMessage());
		}
	}

	public List<Professor> findAll() throws SQLException {
		return dao.findAll();
	}

	public Professor findByMatricula(String matricula) throws SQLException {
		return dao.findByMatricula(matricula);
	}

	public void update(String matricula) {
		try {
			Professor professor = entradaDeDadosProfessorAlteracao(matricula);
			dao.update(professor);
		} catch (SQLException e) {
			System.out.println("Erro ao atualizar professor no banco: " + e.getMessage());
		}
	}

	public void delete(Professor professor) {
		try {
			dao.delete(professor);
		} catch (SQLException e) {
			System.out.println(
					"Erro ao excluir professor (verifique se existem disciplinas vinculadas a ele): " + e.getMessage());
		}
	}

	public Professor entradaDeDadosProfessorCadastro() {
		Professor professor = new Professor();

		System.out.println("Digite Nome:");
		professor.setNome(entradaDeDados.nextLine().trim());

		System.out.println("Digite Telefone:");
		professor.setTelefone(entradaDeDados.nextLine().trim());

		System.out.println("Digite Matrícula:");
		professor.setMatricula(entradaDeDados.nextLine().trim());

		return professor;
	}

	public Professor entradaDeDadosProfessorAlteracao(String matricula) {
		Professor professor = new Professor();
		professor.setMatricula(matricula);

		System.out.println("Alterar Nome (ou Enter para manter):");
		professor.setNome(entradaDeDados.nextLine().trim());

		System.out.println("Alterar Telefone (ou Enter para manter):");
		professor.setTelefone(entradaDeDados.nextLine().trim());

		return professor;
	}
}
