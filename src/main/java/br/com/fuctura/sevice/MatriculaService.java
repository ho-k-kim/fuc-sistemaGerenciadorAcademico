package br.com.fuctura.sevice;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import br.com.fuctura.dao.MatriculaDAO;
import br.com.fuctura.entity.Matricula;

public class MatriculaService {

	private final MatriculaDAO dao = new MatriculaDAO();
	private final Scanner entradaDeDados = new Scanner(System.in);
	private final DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	public void save() {
		try {
			Matricula matricula = entradaDeDadosMatriculaCadastro();
			dao.persist(matricula);
			System.out.println("\n==================================");
			System.out.println("Matrícula cadastrada com sucesso!");
			System.out.println("==================================");
		} catch (SQLException e) {
			System.out.println("Erro ao salvar matrícula no banco: " + e.getMessage());
		}
	}

	public List<Matricula> findAll() throws SQLException {
		return dao.findAll();
	}

	public Matricula findById(Integer id) throws SQLException {
		return dao.findById(id);
	}

	public void update(Integer id) {
		try {
			Matricula matricula = entradaDeDadosMatriculaAtualizar(id);
			dao.update(matricula);
		} catch (SQLException e) {
			System.out.println("Erro ao atualizar matrícula no banco: " + e.getMessage());
		}
	}

	public void delete(Matricula matricula) {
		try {
			dao.delete(matricula);
		} catch (SQLException e) {
			System.out.println("Erro ao excluir matrícula no banco: " + e.getMessage());
		}
	}

	public Matricula entradaDeDadosMatriculaCadastro() {
		Matricula matricula = new Matricula();

		matricula.setDataMatricula(lerDataValida("Digite Data Matrícula (dd/MM/aaaa): "));

		System.out.println("Digite Matrícula do Aluno:");
		matricula.setAlunoMatricula(entradaDeDados.nextLine().trim());

		System.out.println("Digite Código da Disciplina:");
		matricula.setDisciplinaCodigo(entradaDeDados.nextLine().trim());

		return matricula;
	}

	public Matricula entradaDeDadosMatriculaAtualizar(Integer id) {
		Matricula matricula = new Matricula();
		matricula.setId(id);

		matricula.setDataMatricula(lerDataOpcional("Alterar Data Matrícula (dd/MM/aaaa) ou Enter para manter: "));

		System.out.println("Alterar Matrícula Aluno (ou Enter para manter):");
		matricula.setAlunoMatricula(entradaDeDados.nextLine().trim());

		System.out.println("Alterar Código Disciplina (ou Enter para manter):");
		matricula.setDisciplinaCodigo(entradaDeDados.nextLine().trim());

		return matricula;
	}

	private LocalDate lerDataValida(String mensagem) {
		while (true) {
			try {
				System.out.println(mensagem);
				String dataTexto = entradaDeDados.nextLine().trim();
				return LocalDate.parse(dataTexto, formatador);
			} catch (DateTimeParseException e) {
				System.out.println("Data inválida! Use o formato dia/mês/ano (ex: 15/12/2026).");
			}
		}
	}

	private LocalDate lerDataOpcional(String mensagem) {
		while (true) {
			try {
				System.out.println(mensagem);
				String dataTexto = entradaDeDados.nextLine().trim();
				if (dataTexto.isEmpty()) {
					return null;
				}
				return LocalDate.parse(dataTexto, formatador);
			} catch (DateTimeParseException e) {
				System.out.println("Data inválida! Digite no formato dd/MM/aaaa ou pressione Enter para pular.");
			}
		}
	}
}
