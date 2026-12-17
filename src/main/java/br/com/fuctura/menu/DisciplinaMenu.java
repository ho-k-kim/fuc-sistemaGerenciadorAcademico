package br.com.fuctura.menu;

import java.sql.SQLException;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import br.com.fuctura.entity.Disciplina;
import br.com.fuctura.enums.OpcoesEnum;
import br.com.fuctura.sevice.DisciplinaService;

public class DisciplinaMenu {

	private final DisciplinaService service = new DisciplinaService();

	public void menuDisciplina() throws SQLException {
		telaMenuDisciplina();
		Scanner entradaDeDados = new Scanner(System.in);
		String opcaoSelecionada = entradaDeDados.nextLine();

		OpcoesEnum enumSelecionada = null;
		try {
			enumSelecionada = OpcoesEnum.from(opcaoSelecionada);
		} catch (Exception e) {
			System.out.println("\n==================================");
			System.out.println(e.getMessage());
			System.out.println("==================================\n");
			menuDisciplina();
			return;
		}

		if (OpcoesEnum.SAIR == enumSelecionada) {
			System.out.println("--- Sistema Encerrado! ---");

		} else if (OpcoesEnum.CADASTRAR == enumSelecionada) {
			opcaoSelecionada = "C";
			while ("C".equalsIgnoreCase(opcaoSelecionada)) {
				service.save();
				System.out.println("\n==================================");
				System.out.println("Disciplina cadastrada!");
				System.out.println("==================================");
				System.out.println("Digite (C) Continuar ou (S) Voltar ao Menu Disciplina:");
				opcaoSelecionada = entradaDeDados.nextLine();
			}
			if ("S".equalsIgnoreCase(opcaoSelecionada)) {
				System.out.println("==================================");
				menuDisciplina();
			} else {
				System.out.println("--- Sistema Encerrado! ---");
			}

		} else if (OpcoesEnum.LISTAR == enumSelecionada) {
			List<Disciplina> disciplinas = service.findAll();
			if (disciplinas == null || disciplinas.isEmpty()) {
				System.out.println("Não possui disciplina cadastrada!");
			} else {
				System.out.println("==================================");
				System.out.println("=========  LISTAR DISCIPLINA  ====");
				System.out.println("==================================\n");
				int i = 0;
				for (Disciplina d : disciplinas) {
					System.out.println("==================================");
					System.out.println("Sequência: " + (i + 1));
					System.out.println("Nome: " + d.getNome());
					System.out.println("Carga Horária: " + d.getCargaHoraria());
					System.out.println("Código: " + d.getCodigo());
					System.out.println("Matrícula Professor: " + d.getProfessorMatricula());
					i++;
					System.out.println("==================================");
				}
				System.out.println("\n==================================");
				System.out.println("TOTAL DE DISCIPLINAS: " + disciplinas.size());
				System.out.println("==================================");
			}
			System.out.println("\nDigite (S) para voltar Menu Disciplina:");
			opcaoSelecionada = entradaDeDados.nextLine();
			if ("S".equalsIgnoreCase(opcaoSelecionada)) {
				System.out.println("==================================");
				menuDisciplina();
			} else {
				System.out.println("--- Sistema Encerrado! ---");
			}

		} else if (OpcoesEnum.ATUALIZAR == enumSelecionada) {
			System.out.println("Digite o Código:");
			String codigo = entradaDeDados.nextLine();
			if (service.findByCodigo(codigo) == null) {
				System.out.println("\n=====================================");
				System.out.println("Disciplina não encontrada!");
				System.out.println("=====================================");
			} else {
				service.update(codigo);
				Disciplina disciplinaAtualizada = service.findByCodigo(codigo);
				System.out.println("\n==================================");
				System.out.println("Código: " + disciplinaAtualizada.getCodigo());
				System.out.println("Nome: " + disciplinaAtualizada.getNome());
				System.out.println("Carga Horária: " + disciplinaAtualizada.getCargaHoraria());
				System.out.println("Matrícula Professor: " + disciplinaAtualizada.getProfessorMatricula());
				System.out.println("\n==================================");
				System.out.println("Cadastro Alterado!");
				System.out.println("=====================================");
			}

			System.out.println("Digite (S) Voltar ao Menu Disciplina:");
			opcaoSelecionada = entradaDeDados.nextLine();
			if ("S".equalsIgnoreCase(opcaoSelecionada)) {
				System.out.println("=====================================");
				menuDisciplina();
			} else {
				System.out.println("=== Sistema Encerrado! ===");
			}

		} else if (OpcoesEnum.EXCLUIR == enumSelecionada) {
			opcaoSelecionada = "C";
			while ("C".equalsIgnoreCase(opcaoSelecionada)) {
				System.out.println("Digite o Código:");
				String codigo = entradaDeDados.nextLine();
				Disciplina disciplinaEncontrada = service.findByCodigo(codigo);
				if (disciplinaEncontrada == null) {
					System.out.println("\n=====================================");
					System.out.println("Disciplina não encontrada!");
					System.out.println("=====================================");
				} else {
					service.delete(disciplinaEncontrada);
					System.out.println("Disciplina excluída com sucesso!");
				}

				System.out.println("Digite (C) Continuar ou (S) Voltar ao Menu Disciplina:");
				opcaoSelecionada = entradaDeDados.nextLine();
			}
			if ("S".equalsIgnoreCase(opcaoSelecionada)) {
				System.out.println("=====================================");
				menuDisciplina();
			} else {
				System.out.println("=== Sistema Encerrado! ===");
			}

		} else if (OpcoesEnum.VOLTAR == enumSelecionada) {
			MenuPrincipal menuPrincipal = new MenuPrincipal();
			menuPrincipal.menuPrincipal();

		} else {
			menuDisciplina();
		}
	}

	private void telaMenuDisciplina() {
		System.out.println("==================================");
		System.out.println("=======  MENU DISCIPLINA  ========");
		System.out.println("==================================");
		System.out.println("1 - Cadastrar Disciplina");
		System.out.println("2 - Listar Disciplinas");
		System.out.println("3 - Atualizar Disciplina");
		System.out.println("4 - Excluir Disciplina");
		System.out.println("5 - Voltar ao Menu Principal");
		System.out.println("0 - Sair");
		System.out.println("==================================");
		System.out.print("Escolha uma opção: ");
	}

}
