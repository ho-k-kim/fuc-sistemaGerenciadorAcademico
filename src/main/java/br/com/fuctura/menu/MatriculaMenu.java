package br.com.fuctura.menu;

import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

import br.com.fuctura.entity.Matricula;
import br.com.fuctura.enums.OpcoesEnum;
import br.com.fuctura.sevice.MatriculaService;

public class MatriculaMenu {

	private final MatriculaService service = new MatriculaService();

	public void menuMatricula() throws SQLException {
		telaMenuMatricula();
		Scanner entradaDeDados = new Scanner(System.in);
		String opcaoSelecionada = entradaDeDados.nextLine();

		OpcoesEnum enumSelecionada = null;
		try {
			enumSelecionada = OpcoesEnum.from(opcaoSelecionada);
		} catch (Exception e) {
			System.out.println("\n==================================");
			System.out.println(e.getMessage());
			System.out.println("==================================\n");
			menuMatricula();
			return;
		}

		DateTimeFormatter formatadorExibicao = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		if (OpcoesEnum.SAIR == enumSelecionada) {
			System.out.println("--- Sistema Encerrado! ---");

		} else if (OpcoesEnum.CADASTRAR == enumSelecionada) {
			opcaoSelecionada = "C";
			while ("C".equalsIgnoreCase(opcaoSelecionada)) {
				service.save();
				System.out.println("\n==================================");
				System.out.println("Matrícula cadastrada!");
				System.out.println("==================================");
				System.out.println("Digite (C) para Continuar ou (S) Voltar ao Menu Matrícula:");
				opcaoSelecionada = entradaDeDados.nextLine();
			}
			if ("S".equalsIgnoreCase(opcaoSelecionada)) {
				System.out.println("==================================");
				menuMatricula();
			} else {
				System.out.println("--- Sistema Encerrado! ---");
			}

		} else if (OpcoesEnum.LISTAR == enumSelecionada) {
			List<Matricula> matriculas = service.findAll();
			if (matriculas == null || matriculas.isEmpty()) {
				System.out.println("Não possui matrícula cadastrada!");
			} else {
				System.out.println("==================================");
				System.out.println("=========  LISTAR MATRÍCULA  =====");
				System.out.println("==================================\n");
				int i = 0;
				for (Matricula matricula : matriculas) {
					String dataFormatada = (matricula.getDataMatricula() != null)
							? matricula.getDataMatricula().format(formatadorExibicao)
							: "Não informada";

					System.out.println("==================================");
					System.out.println("Sequência: " + (i + 1));
					System.out.println("Id: " + matricula.getId());
					System.out.println("Data Matrícula: " + dataFormatada);
					System.out.println("Matrícula Aluno: " + matricula.getAlunoMatricula());
					System.out.println("Código Disciplina: " + matricula.getDisciplinaCodigo());
					i++;
					System.out.println("==================================");
				}
				System.out.println("\n==================================");
				System.out.println("TOTAL DE MATRÍCULAS: " + matriculas.size());
				System.out.println("==================================");
			}
			System.out.println("\nDigite (S) para voltar Menu Matrícula:");
			opcaoSelecionada = entradaDeDados.nextLine();
			if ("S".equalsIgnoreCase(opcaoSelecionada)) {
				System.out.println("==================================");
				menuMatricula();
			} else {
				System.out.println("--- Sistema Encerrado! ---");
			}

		} else if (OpcoesEnum.ATUALIZAR == enumSelecionada) {
			System.out.println("Digite Id:");
			Integer id = null;
			try {
				id = Integer.parseInt(entradaDeDados.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.println("Id inválido! Digite apenas números.");
				menuMatricula();
				return;
			}

			if (service.findById(id) == null) {
				System.out.println("\n=====================================");
				System.out.println("Matrícula não encontrada!");
				System.out.println("=====================================");
			} else {
				service.update(id);
				Matricula matriculaAtualizada = service.findById(id);
				String dataFormatada = (matriculaAtualizada.getDataMatricula() != null)
						? matriculaAtualizada.getDataMatricula().format(formatadorExibicao)
						: "Não informada";

				System.out.println("\n==================================");
				System.out.println("Id: " + matriculaAtualizada.getId());
				System.out.println("Aluno Matrícula: " + matriculaAtualizada.getAlunoMatricula());
				System.out.println("Código Disciplina: " + matriculaAtualizada.getDisciplinaCodigo());
				System.out.println("Data Matrícula: " + dataFormatada);
				System.out.println("\n==================================");
				System.out.println("Matrícula Alterada!");
				System.out.println("=====================================");
			}

			System.out.println("Digite (S) Voltar ao Menu Matrícula:");
			opcaoSelecionada = entradaDeDados.nextLine();
			if ("S".equalsIgnoreCase(opcaoSelecionada)) {
				System.out.println("=====================================");
				menuMatricula();
			} else {
				System.out.println("=== Sistema Encerrado! ===");
			}

		} else if (OpcoesEnum.EXCLUIR == enumSelecionada) {
			opcaoSelecionada = "C";
			while ("C".equalsIgnoreCase(opcaoSelecionada)) {
				System.out.println("Digite Id:");
				Integer id = null;
				try {
					id = Integer.parseInt(entradaDeDados.nextLine().trim());
				} catch (NumberFormatException e) {
					System.out.println("Id inválido! Digite apenas números.");
					continue;
				}

				Matricula matriculaEncontrada = service.findById(id);
				if (matriculaEncontrada == null) {
					System.out.println("\n=====================================");
					System.out.println("Matrícula não encontrada!");
					System.out.println("=====================================");
				} else {
					service.delete(matriculaEncontrada);
					System.out.println("Matrícula excluída com sucesso!");
				}

				System.out.println("Digite (C) Continuar ou (S) Voltar ao Menu Matrícula:");
				opcaoSelecionada = entradaDeDados.nextLine();
			}
			if ("S".equalsIgnoreCase(opcaoSelecionada)) {
				System.out.println("=====================================");
				menuMatricula();
			} else {
				System.out.println("=== Sistema Encerrado! ===");
			}

		} else if (OpcoesEnum.VOLTAR == enumSelecionada) {
			MenuPrincipal menuPrincipal = new MenuPrincipal();
			menuPrincipal.menuPrincipal();

		} else {
			menuMatricula();
		}
	}

	private void telaMenuMatricula() {
		System.out.println("==================================");
		System.out.println("========  MENU MATRÍCULA  ========");
		System.out.println("==================================");
		System.out.println("1 - Cadastrar Matrícula");
		System.out.println("2 - Listar Matrículas");
		System.out.println("3 - Atualizar Matrícula");
		System.out.println("4 - Excluir Matrícula");
		System.out.println("5 - Voltar ao Menu Principal");
		System.out.println("0 - Sair");
		System.out.println("==================================");
		System.out.print("Escolha uma opção: ");
	}
}
