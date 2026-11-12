package view;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import model.Categoria;
import model.Evento;

public class EventView {
	private Scanner scanner;
	private final DateTimeFormatter formato =
			DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

	public EventView() {
		scanner = new Scanner(System.in);
	}

	// Menu principal
	public int exibirMenu() {

		System.out.println("\n===== SISTEMA DE EVENTOS =====");
		System.out.println("1 - Cadastrar evento");
		System.out.println("2 - Consultar eventos");
		System.out.println("3 - Alterar evento");
		System.out.println("4 - Excluir evento");
		System.out.println("0 - Sair");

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

				System.out.println("Digite um número entre "
						+ minimo + " e " + maximo + ".");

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

		int opcaoCategoria = lerInteiro(
				"Escolha a categoria: ", 1, categorias.length);

		Categoria categoria = categorias[opcaoCategoria - 1];

		LocalDateTime horario = solicitarHorario();

		String descricao = lerTextoObrigatorio("Descrição: ");

		return new Evento(nome, endereco, categoria, horario, descricao);
	}

	// Validação do horário
	private LocalDateTime solicitarHorario() {

		while (true) {

			System.out.print("Horário (dd/MM/yyyy HH:mm): ");
			String entrada = scanner.nextLine();

			try {
				return LocalDateTime.parse(entrada, formato);

			} catch (DateTimeParseException e) {
				System.out.println(
						"Data ou horário inválido. Tente novamente.");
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
}
