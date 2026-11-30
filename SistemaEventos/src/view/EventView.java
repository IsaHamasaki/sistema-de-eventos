package view;

import model.Participacao;
import model.Usuario;
import model.Organizador;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import model.Categoria;
import model.Evento;

public class EventView {
	private Scanner scanner;
	private final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

	public EventView() {
		scanner = new Scanner(System.in);
	}

	// Menu principal
	public int exibirMenuOrganizador() {
		System.out.println("\n===== MENU DO ORGANIZADOR =====");
		System.out.println("1 - Cadastrar evento");
		System.out.println("2 - Consultar eventos");
		System.out.println("3 - Alterar evento");
		System.out.println("4 - Excluir evento");
		System.out.println("0 - Sair da conta");

		return lerInteiro("Escolha uma opção: ", 0, 4);
	}

	// Leitura de números com validação
	private int lerInteiro(String mensagem, int minimo, int maximo) {
		while (true) {
			System.out.print(mensagem);
			String entrada = scanner.nextLine();
			try {
				int numero = Integer.parseInt(entrada);

				if (numero >= minimo && numero <= maximo) {
					return numero;
				}

				System.out.println("Digite um número entre " + minimo + " e " + maximo + ".");

			} catch (NumberFormatException e) {
				System.out.println("Entrada inválida. Digite um número.");
			}
		}
	}

	// Leitura de textos obrigatórios
	private String lerTextoObrigatorio(String mensagem) {
		while (true) {
			System.out.print(mensagem);
			String texto = scanner.nextLine().trim();

			if (!texto.isEmpty()) {
				return texto;
			}

			System.out.println("Este campo é obrigatório. Tente novamente.");
		}
	}

	// Solicita os dados do evento
	public Evento solicitarDadosEvento() {
		System.out.println("\n===== DADOS DO EVENTO =====");
		String nome = lerTextoObrigatorio("Nome: ");
		String endereco = lerTextoObrigatorio("Endereço: ");
		Categoria[] categorias = Categoria.values();
	
		System.out.println("\nCategorias disponíveis:");

		for (int i = 0; i < categorias.length; i++) {
			System.out.println((i + 1) + " - " + categorias[i]);
		}

		int opcaoCategoria = lerInteiro("Escolha a categoria: ", 1, categorias.length);

		Categoria categoria = categorias[opcaoCategoria - 1];

		LocalDateTime horario = solicitarHorario("Horário de início (dd/MM/yyyy HH:mm): ");

		LocalDateTime horarioTermino;

		while (true) {
			horarioTermino = solicitarHorario("Horário de término (dd/MM/yyyy HH:mm): ");

			if (horarioTermino.isAfter(horario)) {
				break;
			}

			System.out.println("O término deve ocorrer depois do início. Tente novamente.");
		}

		String descricao = lerTextoObrigatorio("Descrição: ");

		return new Evento(nome, endereco, categoria, horario, horarioTermino, descricao);
	}

	// Validação do horário
	private LocalDateTime solicitarHorario(String mensagem) {
		while (true) {
			System.out.print(mensagem);

			String entrada = scanner.nextLine();

			try {
				return LocalDateTime.parse(entrada,formato);

			} catch (DateTimeParseException e) {
				System.out.println("Data ou horário inválido. Tente novamente.");
			}
		}
	}

	// Solicita o ID
	public int solicitarId() {
		return lerInteiro("Digite o ID do evento: ", 1, Integer.MAX_VALUE);
	}

	// Confirmação antes de excluir
	public boolean confirmarExclusao() {
		while (true) {
			System.out.print("Deseja realmente excluir? (S/N): ");
			String resposta = scanner.nextLine().trim();

			if (resposta.equalsIgnoreCase("S")) {
				return true;
			}

			if (resposta.equalsIgnoreCase("N")) {
				return false;
			}

			System.out.println("Digite S para sim ou N para não.");
		}
	}

	// Exibe os eventos cadastrados
	public void exibirEventos(List<Evento> eventos) {
		if (eventos.isEmpty()) {
			System.out.println("\nNenhum evento cadastrado.");
			return;
		}

		System.out.println("\n===== EVENTOS CADASTRADOS =====");

		for (Evento evento : eventos) {
			System.out.println(evento);
		}
	}

	// Exibe uma mensagem
	public void exibirMensagem(String mensagem) {
		System.out.println(mensagem);
	}

	public int exibirMenuPrincipal() {
		System.out.println("\n===== SISTEMA DE EVENTOS =====");
		System.out.println("1 - Cadastrar usuário");
		System.out.println("2 - Cadastrar organizador");
		System.out.println("3 - Realizar login");
		System.out.println("0 - Sair");

		return lerInteiro("Escolha uma opção: ", 0, 3);
	}

	// Menu do usuário
	public int exibirMenuUsuario() {
		System.out.println("\n===== MENU DO USUÁRIO =====");
		System.out.println("1 - Consultar eventos");
		System.out.println("2 - Confirmar participação");
		System.out.println("3 - Minhas participações");
		System.out.println("4 - Cancelar participação");
		System.out.println("0 - Sair da conta");

		return lerInteiro("Escolha uma opção: ", 0, 4);
	}

	// Solicita os dados para cadastro de usuário
	public Usuario solicitarDadosUsuario() {
		System.out.println("\n===== CADASTRO DE USUÁRIO =====");

		String nome = lerTextoObrigatorio("Nome: ");
		String email = solicitarEmailCadastro();
		String telefone = solicitarTelefoneCadastro();
		String senha = lerTextoObrigatorio("Senha: ");

		return new Usuario(nome, email, telefone, senha);
	}

	// Solicita os dados para cadastro de organizador
	public Organizador solicitarDadosOrganizador() {

		System.out.println("\n===== CADASTRO DE ORGANIZADOR =====");
		String nome = lerTextoObrigatorio("Nome: ");
		String email = solicitarEmailCadastro();
		String telefone = solicitarTelefoneCadastro();
		String senha = lerTextoObrigatorio("Senha: ");

		return new Organizador(nome, email, telefone, senha);
	}

	// Validação básica do e-mail durante o cadastro
	private String solicitarEmailCadastro() {

	    while (true) {

	        String email = lerTextoObrigatorio("E-mail: ");

	        String formatoEmail = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

	        if (email.matches(formatoEmail)) {
	            return email;
	        }

	        System.out.println("E-mail inválido. Digite um endereço válido.");
	    }
	}
	
	// Validação básica do telefone durante o cadastro
	private String solicitarTelefoneCadastro() {

	    while (true) {

	        String telefone =
	                lerTextoObrigatorio("Telefone: ");

	        String numeros = telefone.replaceAll("\\D", "");

	        if (numeros.length() == 10 || numeros.length() == 11) {
	            return telefone;
	        }

	        System.out.println(
	                "Telefone inválido. Informe DDD e número (10 ou 11 dígitos)."
	        );
	    }
	}

	// Solicita o e-mail para login
	public String solicitarEmailLogin() {
		return lerTextoObrigatorio("E-mail: ");
	}

	// Solicita a senha para login
	public String solicitarSenhaLogin() {
		return lerTextoObrigatorio("Senha: ");
	}

	public void exibirParticipacoes(List<Participacao> participacoes) {
		if (participacoes.isEmpty()) {
			System.out.println("\nVocê ainda não possui participações cadastradas.");
			return;
		}

		System.out.println("\n===== MINHAS PARTICIPAÇÕES =====");
		for (Participacao participacao : participacoes) {
			System.out.println(participacao);
		}
	}

	public int solicitarIdParticipacao() {
		return lerInteiro("Digite o ID da participação: ", 1, Integer.MAX_VALUE);
	}
}
