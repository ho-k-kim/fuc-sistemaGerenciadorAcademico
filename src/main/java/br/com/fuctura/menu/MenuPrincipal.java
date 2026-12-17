package br.com.fuctura.menu;

import java.sql.SQLException;
import java.util.Scanner;

public class MenuPrincipal {

	private final Scanner entradaDeDados = new Scanner(System.in);

	public void menuPrincipal() throws SQLException {
		telaMenuPrincipal();
		String opcaoSelecionada = entradaDeDados.nextLine().trim();

		if ("0".equals(opcaoSelecionada)) {
			System.out.println("--- Sistema Encerrado! ---");

		} else if ("1".equals(opcaoSelecionada)) {
			AlunoMenu alunoMenu = new AlunoMenu();
			alunoMenu.menuAluno();

		} else if ("2".equals(opcaoSelecionada)) {
			DisciplinaMenu disciplinaMenu = new DisciplinaMenu();
			disciplinaMenu.menuDisciplina();

		} else if ("3".equals(opcaoSelecionada)) {
			MatriculaMenu matriculaMenu = new MatriculaMenu();
			matriculaMenu.menuMatricula();

		} else if ("4".equals(opcaoSelecionada)) {
			ProfessorMenu professorMenu = new ProfessorMenu();
			professorMenu.menuProfessor();

		} else {
			System.out.println("\n==================================");
			System.out.println("Opção Selecionada não Existe");
			System.out.println("==================================\n");
			menuPrincipal();
		}
	}

	private void telaMenuPrincipal() {
		System.out.println("==================================");
		System.out.println("========  MENU PRINCIPAL  ========");
		System.out.println("==================================");
		System.out.println("1 - Menu Aluno");
		System.out.println("2 - Menu Disciplina");
		System.out.println("3 - Menu Matrícula");
		System.out.println("4 - Menu Professor");
		System.out.println("0 - Sair");
		System.out.println("==================================");
		System.out.print("Escolha uma opção: ");
	}
}
