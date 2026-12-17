package br.com.fuctura.menu;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import br.com.fuctura.entity.Aluno;
import br.com.fuctura.enums.OpcoesEnum;
import br.com.fuctura.sevice.AlunoService;

public class AlunoMenu {

	private final AlunoService service = new AlunoService();

	public void menuAluno() throws SQLException {
		telaMenuAluno();
		Scanner entradaDeDados = new Scanner(System.in);
		String opcaoSelecionada = entradaDeDados.nextLine();

		OpcoesEnum enumSelecionada = null;
		try {
			enumSelecionada = OpcoesEnum.from(opcaoSelecionada);
		} catch (Exception e) {
			System.out.println("\n==================================");
			System.out.println(e.getMessage());
			System.out.println("==================================\n");
			menuAluno();
			return;
		}

		if (OpcoesEnum.SAIR == enumSelecionada) {
			System.out.println("--- Sistema Encerrado! ---");

		} else if (OpcoesEnum.CADASTRAR == enumSelecionada) {
			opcaoSelecionada = "C";
			while ("C".equalsIgnoreCase(opcaoSelecionada)) {
				service.save();
				System.out.println("\n==================================");
				System.out.println("Aluno cadastrado!");
				System.out.println("==================================");
				System.out.println("Digite (C) Continuar ou (S) Voltar ao Menu Aluno:");
				opcaoSelecionada = entradaDeDados.nextLine();
			}
			if ("S".equalsIgnoreCase(opcaoSelecionada)) {
				System.out.println("==================================");
				menuAluno();
			} else {
				System.out.println("--- Sistema Encerrado! ---");
			}

		} else if (OpcoesEnum.LISTAR == enumSelecionada) {
			List<Aluno> alunos = service.findAll();
			if (alunos == null || alunos.isEmpty()) {
				System.out.println("Não possui aluno cadastrado!");
			} else {
				System.out.println("==================================");
				System.out.println("=========  LISTAR ALUNO  =========");
				System.out.println("==================================\n");
				int i = 0;
				for (Aluno aluno : alunos) {
					System.out.println("==================================");
					System.out.println("Sequência: " + (i + 1));
					System.out.println("Matrícula: " + aluno.getMatricula());
					System.out.println("Nome: " + aluno.getNome());
					System.out.println("Idade: " + aluno.getIdade());
					System.out.println("Celular: " + aluno.getCelular());
					i++;
					System.out.println("==================================");
				}
				System.out.println("\n==================================");
				System.out.println("TOTAL DE ALUNOS: " + alunos.size());
				System.out.println("==================================");
			}
			System.out.println("\nDigite (S) para voltar Menu Aluno:");
			opcaoSelecionada = entradaDeDados.nextLine();
			if ("S".equalsIgnoreCase(opcaoSelecionada)) {
				System.out.println("==================================");
				menuAluno();
			} else {
				System.out.println("--- Sistema Encerrado! ---");
			}

		} else if (OpcoesEnum.ATUALIZAR == enumSelecionada) {
			System.out.println("Digite Matrícula:");
			String matricula = entradaDeDados.nextLine();
			if (service.findByMatricula(matricula) == null) {
				System.out.println("\n=====================================");
				System.out.println("Aluno não encontrado!");
				System.out.println("=====================================");
			} else {
				service.update(matricula);
				Aluno alunoAtualizado = service.findByMatricula(matricula);
				System.out.println("\n==================================");
				System.out.println("Matrícula: " + alunoAtualizado.getMatricula());
				System.out.println("Nome: " + alunoAtualizado.getNome());
				System.out.println("Idade: " + alunoAtualizado.getIdade());
				System.out.println("Celular: " + alunoAtualizado.getCelular());
				System.out.println("\n==================================");
				System.out.println("Cadastro Alterado!");
				System.out.println("=====================================");
			}

			System.out.println("Digite (S) Voltar ao Menu Aluno:");
			opcaoSelecionada = entradaDeDados.nextLine();
			if ("S".equalsIgnoreCase(opcaoSelecionada)) {
				System.out.println("=====================================");
				menuAluno();
			} else {
				System.out.println("=== Sistema Encerrado! ===");
			}

		} else if (OpcoesEnum.EXCLUIR == enumSelecionada) {
			opcaoSelecionada = "C";
			while ("C".equalsIgnoreCase(opcaoSelecionada)) {
				System.out.println("Digite Matrícula:");
				String matricula = entradaDeDados.nextLine();
				Aluno alunoEncontrado = service.findByMatricula(matricula);
				if (alunoEncontrado == null) {
					System.out.println("\n=====================================");
					System.out.println("Aluno não encontrado!");
					System.out.println("=====================================");
				} else {
					service.delete(alunoEncontrado);
					System.out.println("Aluno excluído com sucesso!");
				}

				System.out.println("Digite (C) Continuar ou (S) Voltar ao Menu Aluno:");
				opcaoSelecionada = entradaDeDados.nextLine();
			}
			if ("S".equalsIgnoreCase(opcaoSelecionada)) {
				System.out.println("=====================================");
				menuAluno();
			} else {
				System.out.println("=== Sistema Encerrado! ===");
			}

		} else if (OpcoesEnum.VOLTAR == enumSelecionada) {
			MenuPrincipal menuPrincipal = new MenuPrincipal();
			menuPrincipal.menuPrincipal();

		} else {
			menuAluno();
		}
	}

	private void telaMenuAluno() {
		System.out.println("==================================");
		System.out.println("==========  MENU ALUNO  ==========");
		System.out.println("==================================");
		System.out.println("1 - Cadastrar Aluno");
		System.out.println("2 - Listar Alunos");
		System.out.println("3 - Atualizar Aluno");
		System.out.println("4 - Excluir Aluno");
		System.out.println("5 - Voltar ao Menu Principal");
		System.out.println("0 - Sair");
		System.out.println("==================================");
		System.out.print("Escolha uma opção: ");
	}
}
