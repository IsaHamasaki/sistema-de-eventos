	package model;
	
	public class Usuario extends Pessoa {
		private static final long serialVersionUID = -9217941948426702632L;
	
		// Construtor
		public Usuario(String nome, String email, String telefone, String senha) {
			super(nome, email, telefone, senha);
		}
	
		// Implementação do método abstrato de validação herdado de Pessoa
		@Override
		public boolean validarDados() {
			return validarDadosComuns();
		}
	
		// Implementação do método abstrato de exibição herdado de Pessoa
		@Override
		public void exibirDados() {
			System.out.println("\n===== DADOS DO USUÁRIO =====");
			System.out.println("ID: " + getId());
			System.out.println("Nome: " + getNome());
			System.out.println("E-mail: " + getEmail());
			System.out.println("Telefone: " + getTelefone());
		}
	}
