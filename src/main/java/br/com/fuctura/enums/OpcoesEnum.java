package br.com.fuctura.enums;

public enum OpcoesEnum {
	SAIR("0"), CADASTRAR("1"), LISTAR("2"), ATUALIZAR("3"), EXCLUIR("4"), VOLTAR("5");

	private final String opcaoSelecionada;

	private OpcoesEnum(String opcaoSelecionada) {
		this.opcaoSelecionada = opcaoSelecionada;
	}

	public String getOpcaoSelecionada() {
		return opcaoSelecionada;
	}

	public static OpcoesEnum from(String opcaoSelecionada) {
		if (opcaoSelecionada != null) {
			for (OpcoesEnum opcao : OpcoesEnum.values()) {
				if (opcao.getOpcaoSelecionada().equalsIgnoreCase(opcaoSelecionada.trim())) {
					return opcao;
				}
			}
		}
		throw new RuntimeException("Opção Selecionada não Existe");
	}
}
