package model;

public class Organizador extends Pessoa {
	private static final long serialVersionUID = 1743841825116586382L;

	// Construtor
	public Organizador(String nome, String email, String telefone, String senha) {
		super(nome, email, telefone, senha);
	}

	// Implementação do método abstrato de validação
	@Override
	public boolean validarDados() {
		return validarDadosComuns();
	}

	// Implementação do método abstrato de exibição
	@Override
	public void exibirDados() {
		System.out.println("\n===== DADOS DO ORGANIZADOR =====");
		System.out.println("ID: " + getId());
		System.out.println("Nome: " + getNome());
		System.out.println("E-mail: " + getEmail());
		System.out.println("Telefone: " + getTelefone());
	}
}
