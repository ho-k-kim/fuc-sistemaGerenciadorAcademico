package br.com.fuctura.menu;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import br.com.fuctura.entity.Professor;
import br.com.fuctura.enums.OpcoesEnum;
import br.com.fuctura.sevice.ProfessorService;

public class ProfessorMenu {

	private final ProfessorService service = new ProfessorService();

	public void menuProfessor() throws SQLException {
		telaMenuProfessor();
		Scanner entradaDeDados = new Scanner(System.in);
		String opcaoSelecionada = entradaDeDados.nextLine();

		OpcoesEnum enumSelecionada = null;
		try {
			enumSelecionada = OpcoesEnum.from(opcaoSelecionada);
		} catch (Exception e) {
			System.out.println("\n==================================");
			System.out.println(e.getMessage());
			System.out.println("==================================\n");
			menuProfessor();
			return;
		}

		if (OpcoesEnum.SAIR == enumSelecionada) {
			System.out.println("--- Sistema Encerrado! ---");

		} else if (OpcoesEnum.CADASTRAR == enumSelecionada) {
			opcaoSelecionada = "C";
			while ("C".equalsIgnoreCase(opcaoSelecionada)) {
				service.save();
				System.out.println("\n==================================");
				System.out.println("Professor cadastrado!");
				System.out.println("==================================");
				System.out.println("Digite (C) para Continuar ou (S) Voltar ao Menu Professor:");
				opcaoSelecionada = entradaDeDados.nextLine();
			}
			if ("S".equalsIgnoreCase(opcaoSelecionada)) {
				System.out.println("==================================");
				menuProfessor();
			} else {
				System.out.println("--- Sistema Encerrado! ---");
			}

		} else if (OpcoesEnum.LISTAR == enumSelecionada) {
			List<Professor> professores = service.findAll();
			if (professores == null || professores.isEmpty()) {
				System.out.println("Não possui professor cadastrado!");
			} else {
				System.out.println("==================================");
				System.out.println("======= LISTA DE PROFESSORES =====");
				System.out.println("==================================");
				int i = 0;
				for (Professor p : professores) {
					System.out.println("==================================");
					System.out.println("Sequência: " + (i + 1));
					System.out.println("Nome: " + p.getNome());
					System.out.println("Telefone: " + p.getTelefone());
					System.out.println("Matrícula: " + p.getMatricula());
					i++;
					System.out.println("==================================");
				}
				System.out.println("\n==================================");
				System.out.println("TOTAL DE PROFESSORES: " + professores.size());
				System.out.println("==================================");
			}
			System.out.println("\nDigite (S) para voltar Menu Professor:");
			opcaoSelecionada = entradaDeDados.nextLine();
			if ("S".equalsIgnoreCase(opcaoSelecionada)) {
				System.out.println("==================================");
				menuProfessor();
			} else {
				System.out.println("--- Sistema Encerrado! ---");
			}

		} else if (OpcoesEnum.ATUALIZAR == enumSelecionada) {
			System.out.println("Digite Matrícula:");
			String matricula = entradaDeDados.nextLine();
			if (service.findByMatricula(matricula) == null) {
				System.out.println("\n=====================================");
				System.out.println("Professor não encontrado!");
				System.out.println("=====================================");
			} else {
				service.update(matricula);
				Professor professorAtualizado = service.findByMatricula(matricula);
				System.out.println("\n==================================");
				System.out.println("Matrícula: " + professorAtualizado.getMatricula());
				System.out.println("Nome: " + professorAtualizado.getNome());
				System.out.println("Telefone: " + professorAtualizado.getTelefone());
				System.out.println("\n==================================");
				System.out.println("Cadastro Alterado!");
				System.out.println("=====================================");
			}

			System.out.println("Digite (S) Voltar ao Menu Professor:");
			opcaoSelecionada = entradaDeDados.nextLine();
			if ("S".equalsIgnoreCase(opcaoSelecionada)) {
				System.out.println("=====================================");
				menuProfessor();
			} else {
				System.out.println("=== Sistema Encerrado! ===");
			}

		} else if (OpcoesEnum.EXCLUIR == enumSelecionada) {
			opcaoSelecionada = "C";
			while ("C".equalsIgnoreCase(opcaoSelecionada)) {
				System.out.println("Digite Matrícula:");
				String matricula = entradaDeDados.nextLine();
				Professor professorEncontrado = service.findByMatricula(matricula);
				if (professorEncontrado == null) {
					System.out.println("\n=====================================");
					System.out.println("Professor não encontrado!");
					System.out.println("=====================================");
				} else {
					service.delete(professorEncontrado);
					System.out.println("Professor excluído com sucesso!");
				}

				System.out.println("Digite (C) Continuar ou (S) Voltar ao Menu Professor:");
				opcaoSelecionada = entradaDeDados.nextLine();
			}
			if ("S".equalsIgnoreCase(opcaoSelecionada)) {
				System.out.println("=====================================");
				menuProfessor();
			} else {
				System.out.println("=== Sistema Encerrado! ===");
			}

		} else if (OpcoesEnum.VOLTAR == enumSelecionada) {
			MenuPrincipal menuPrincipal = new MenuPrincipal();
			menuPrincipal.menuPrincipal();

		} else {
			menuProfessor();
		}
	}

	private void telaMenuProfessor() {
		System.out.println("==================================");
		System.out.println("========  MENU PROFESSOR  ========");
		System.out.println("==================================");
		System.out.println("1 - Cadastrar Professor");
		System.out.println("2 - Listar Professores");
		System.out.println("3 - Atualizar Professor");
		System.out.println("4 - Excluir Professor");
		System.out.println("5 - Voltar ao Menu Principal");
		System.out.println("0 - Sair");
		System.out.println("==================================");
		System.out.print("Escolha uma opção: ");
	}
}
