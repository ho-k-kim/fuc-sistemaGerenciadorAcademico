package br.com.fuctura.sevice;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import br.com.fuctura.dao.AlunoDAO;
import br.com.fuctura.entity.Aluno;

public class AlunoService {

	private final AlunoDAO dao = new AlunoDAO();
	private final Scanner entradaDeDados = new Scanner(System.in);

	public void save() {
		try {
			Aluno aluno = entradaDeDadosAlunoCadastro();
			dao.persist(aluno);
		} catch (SQLException e) {
			System.out.println("Erro ao salvar aluno no banco: " + e.getMessage());
		}
	}

	public List<Aluno> findAll() throws SQLException {
		return dao.findAll();
	}

	public Aluno findByMatricula(String matricula) throws SQLException {
		return dao.findByMatricula(matricula);
	}

	public void update(String matricula) {
		try {
			Aluno aluno = entradaDeDadosAlunoAlteracao(matricula);
			dao.update(aluno);
		} catch (SQLException e) {
			System.out.println("Erro ao atualizar aluno no banco: " + e.getMessage());
		}
	}

	public void delete(Aluno aluno) {
		try {
			dao.delete(aluno);
		} catch (SQLException e) {
			System.out.println("Erro ao excluir aluno no banco: " + e.getMessage());
		}
	}

	public Aluno entradaDeDadosAlunoCadastro() {
		Aluno aluno = new Aluno();

		System.out.println("Digite Nome:");
		aluno.setNome(entradaDeDados.nextLine().trim());

		aluno.setIdade(lerIdade("Digite Idade:"));

		System.out.println("Digite Celular:");
		aluno.setCelular(entradaDeDados.nextLine().trim());

		return aluno;
	}

	public Aluno entradaDeDadosAlunoAlteracao(String matricula) {
		Aluno aluno = new Aluno();
		aluno.setMatricula(matricula); // Garante que a matrícula vai para o WHERE do UPDATE!

		System.out.println("Alterar Nome (ou Enter para manter):");
		aluno.setNome(entradaDeDados.nextLine().trim());

		aluno.setIdade(lerIdade("Alterar Idade (ou Enter para manter):"));

		System.out.println("Alterar Celular (ou Enter para manter):");
		aluno.setCelular(entradaDeDados.nextLine().trim());

		return aluno;
	}

	// Método auxiliar: converte texto em número e retorna 0 se for vazio ou
	// inválido
	private int lerIdade(String mensagem) {
		System.out.println(mensagem);
		String idadeTexto = entradaDeDados.nextLine().trim();

		if (idadeTexto.matches("\\d+")) {
			return Integer.parseInt(idadeTexto);
		}
		return 0; // Se apertar Enter ou digitar texto, retorna 0 (ignorado no UPDATE condicional)
	}
}
