package br.com.fuctura.sevice;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import br.com.fuctura.dao.DisciplinaDAO;
import br.com.fuctura.entity.Disciplina;

public class DisciplinaService {

	private final DisciplinaDAO dao = new DisciplinaDAO();
	private final Scanner entradaDeDados = new Scanner(System.in);

	public void save() {
		try {
			Disciplina disciplina = entradaDeDadosDisciplinaCadastro();
			dao.persist(disciplina);
		} catch (SQLException e) {
			System.out.println(
					"Erro ao salvar disciplina (verifique se o código já existe ou se a matrícula do professor é válida): "
							+ e.getMessage());
		}
	}

	public List<Disciplina> findAll() throws SQLException {
		return dao.findAll();
	}

	public Disciplina findByCodigo(String codigo) throws SQLException {
		return dao.findByCodigo(codigo);
	}

	public void update(String codigo) {
		try {
			Disciplina disciplina = entradaDeDadosDisciplinaAlteracao(codigo);
			dao.update(disciplina);
		} catch (SQLException e) {
			System.out.println(
					"Erro ao atualizar disciplina (verifique se a matrícula do professor é válida): " + e.getMessage());
		}
	}

	public void delete(Disciplina disciplina) {
		try {
			dao.delete(disciplina);
		} catch (SQLException e) {
			System.out.println(
					"Erro ao excluir disciplina (verifique se existem matrículas vinculadas a ela): " + e.getMessage());
		}
	}

	public Disciplina entradaDeDadosDisciplinaCadastro() {
		Disciplina disciplina = new Disciplina();

		System.out.println("Digite Nome:");
		disciplina.setNome(entradaDeDados.nextLine().trim());

		System.out.println("Digite Carga Horária:");
		disciplina.setCargaHoraria(entradaDeDados.nextLine().trim());

		System.out.println("Digite Código:");
		disciplina.setCodigo(entradaDeDados.nextLine().trim());

		System.out.println("Digite Matrícula Professor:");
		disciplina.setProfessorMatricula(entradaDeDados.nextLine().trim());

		return disciplina;
	}

	public Disciplina entradaDeDadosDisciplinaAlteracao(String codigo) {
		Disciplina disciplina = new Disciplina();
		disciplina.setCodigo(codigo); // Garante que o código vai para o WHERE do UPDATE!

		System.out.println("Alterar Nome (ou Enter para manter):");
		disciplina.setNome(entradaDeDados.nextLine().trim());

		System.out.println("Alterar Carga Horária (ou Enter para manter):");
		disciplina.setCargaHoraria(entradaDeDados.nextLine().trim());

		System.out.println("Alterar Matrícula Professor (ou Enter para manter):");
		disciplina.setProfessorMatricula(entradaDeDados.nextLine().trim());

		return disciplina;
	}
}
