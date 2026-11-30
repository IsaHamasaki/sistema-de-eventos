package controller;

import model.EventModel;
import model.StatusEvento;
import model.Participacao;
import model.ParticipacaoModel;
import model.Evento;
import model.Organizador;
import model.Pessoa;
import model.PessoaModel;
import model.Usuario;
import view.EventView;
import java.io.IOException;
import java.util.List;

public class EventController {
	private EventModel eventModel;
	private PessoaModel pessoaModel;
	private EventView view;
	private ParticipacaoModel participacaoModel;
	
	// Construtor
	public EventController(EventModel eventModel, PessoaModel pessoaModel, ParticipacaoModel participacaoModel, EventView view) {
		this.eventModel = eventModel;
		this.pessoaModel = pessoaModel;
		this.participacaoModel = participacaoModel;
		this.view = view;
	}

	// Menu principal
	public void iniciar() {
		int opcao;

		do {
			opcao = view.exibirMenuPrincipal();
			switch (opcao) {

			case 1:
				cadastrarUsuario();
				break;

			case 2:
				cadastrarOrganizador();
				break;

			case 3:
				realizarLogin();
				break;

			case 0:
				view.exibirMensagem("Sistema encerrado.");
				break;
			}
		} while (opcao != 0);
	}

	// Cadastro de usuário
	private void cadastrarUsuario() {
		Usuario usuario = view.solicitarDadosUsuario();
		cadastrarPessoa(usuario);
	}

	// Cadastro de organizador
	private void cadastrarOrganizador() {
		Organizador organizador = view.solicitarDadosOrganizador();
		cadastrarPessoa(organizador);
	}

	// Método compartilhado de cadastro
	private void cadastrarPessoa(Pessoa pessoa) {
		if (!pessoa.validarDados()) {
			view.exibirMensagem("Dados inválidos.");
			return;
		}

		try {
			boolean cadastrado = pessoaModel.cadastrarPessoa(pessoa);

			if (cadastrado) {
				view.exibirMensagem("Cadastro realizado com sucesso! ID: " + pessoa.getId());
			} else {
				view.exibirMensagem("Este e-mail já está cadastrado ou os dados são inválidos.");
			}

		} catch (IOException e) {
			view.exibirMensagem("Erro ao salvar o cadastro no arquivo.");
		}
	}

	// Login
	private void realizarLogin() {
		view.exibirMensagem("\n===== LOGIN =====");
		String email = view.solicitarEmailLogin();
		String senha = view.solicitarSenhaLogin();
		Pessoa pessoa = pessoaModel.autenticar(email, senha);

		if (pessoa == null) {
			view.exibirMensagem("E-mail ou senha incorretos.");
			return;
		}

		view.exibirMensagem("Bem-vindo(a), " + pessoa.getNome() + "!");

		// Verifica o perfil da pessoa
		if (pessoa instanceof Organizador) {
			menuOrganizador();
		} else if (pessoa instanceof Usuario) {
			menuUsuario((Usuario) pessoa);
		}
	}

	// Menu do organizador
	private void menuOrganizador() {
		int opcao;

		do {
			opcao = view.exibirMenuOrganizador();
			switch (opcao) {

			case 1:
				cadastrarEvento();
				break;

			case 2:
				consultarEventos();
				break;

			case 3:
				alterarEvento();
				break;

			case 4:
				excluirEvento();
				break;

			case 0:
				view.exibirMensagem("Você saiu da sua conta.");
				break;
			}
		} while (opcao != 0);
	}

	// Menu do usuário
	private void menuUsuario(Usuario usuario) {
		int opcao;

		do {
			opcao = view.exibirMenuUsuario();
			switch (opcao) {

			case 1:
				consultarEventos();
				break;

			case 2:
				confirmarParticipacao(usuario);
				break;

			case 3:
				minhasParticipacoes(usuario);
				break;

			case 4:
				cancelarParticipacao(usuario);
				break;

			case 0:
				view.exibirMensagem("Você saiu da sua conta.");
				break;
			}
		} while (opcao != 0);
	}

	// Cadastrar evento
	public void cadastrarEvento() {
		Evento evento = view.solicitarDadosEvento();
		if (!evento.validarDados()) {
			view.exibirMensagem("Dados inválidos.");
			return;
		}

		try {
			eventModel.salvarEvento(evento);
			view.exibirMensagem("Evento cadastrado e salvo com sucesso!");

		} catch (IOException e) {
			view.exibirMensagem("Erro ao salvar o evento no arquivo.");
		}
	}

	// Consultar eventos
	public void consultarEventos() {
		view.exibirEventos(eventModel.carregarEventos());
	}

	// Alterar eventos
	public void alterarEvento() {
		int id = view.solicitarId();

		Evento eventoExistente = eventModel.buscarEventoPorId(id);

		if (eventoExistente == null) {
			view.exibirMensagem("Evento não encontrado.");
			return;
		}
		
		view.exibirMensagem("\nInforme os novos dados do evento:");

		Evento dadosAtualizados = view.solicitarDadosEvento();

		if (!dadosAtualizados.validarDados()) {
			view.exibirMensagem("Dados inválidos.");
			return;
		}

		try {
			boolean atualizado = eventModel.atualizarEvento(id, dadosAtualizados);

			if (atualizado) {
				view.exibirMensagem("Evento alterado e salvo com sucesso!");
			}

		} catch (IOException e) {
			view.exibirMensagem("Erro ao salvar as alterações no arquivo.");
		}
	}

	// Excluir evento
	public void excluirEvento() {
		int id = view.solicitarId();

		Evento evento = eventModel.buscarEventoPorId(id);

		if (evento == null) {
			view.exibirMensagem("Evento não encontrado.");
			return;
		}

		view.exibirMensagem("\nEvento selecionado:");
		System.out.println(evento);

		if (view.confirmarExclusao()) {
			try {
				boolean excluido = eventModel.excluirEvento(id);

				if (excluido) {
					view.exibirMensagem("Evento excluído com sucesso!");
				}

			} catch (IOException e) {
				view.exibirMensagem("Erro ao salvar a exclusão no arquivo.");
			}

		} else {
			view.exibirMensagem("Exclusão cancelada.");
		}
	}

	private void confirmarParticipacao(Usuario usuario) {

		// Mostra os eventos disponíveis
		consultarEventos();

		// Solicita o ID do evento
		int idEvento = view.solicitarId();

		Evento evento = eventModel.buscarEventoPorId(idEvento);

		// Verifica se o evento existe
		if (evento == null) {
			view.exibirMensagem("Evento não encontrado.");
			return;
		}

		// Verifica a situação atual do evento
		StatusEvento situacao = evento.verificarStatus();

		// Não permite participação em eventos encerrados
		// ou sem horário de término informado
		if (situacao == null ||
		        situacao == StatusEvento.ENCERRADO) {

		    view.exibirMensagem(
		            "Não é possível participar deste evento, "
		            + "pois ele já foi encerrado ou possui horário pendente."
		    );

		    return;
		}

		// Verifica se o usuário já confirmou presença
		if (participacaoModel.possuiParticipacaoConfirmada(
				usuario.getId(), evento.getId())) {
			view.exibirMensagem("Você já confirmou participação neste evento.");
			return;
		}

		try {
			boolean confirmado = participacaoModel.confirmarParticipacao(usuario, evento);

			if (confirmado) {
				view.exibirMensagem("Participação confirmada com sucesso!");
			} else {
				view.exibirMensagem("Não foi possível confirmar a participação.");
			}

		} catch (IOException e) {
			view.exibirMensagem("Erro ao salvar a participação no arquivo.");
		}
	}

	private void minhasParticipacoes(Usuario usuario) {
		List<Participacao> participacoes = participacaoModel.listarParticipacoesUsuario(usuario);
		view.exibirParticipacoes(participacoes);
	}

	private void cancelarParticipacao(Usuario usuario) {
		// Exibe as participações do usuário
		minhasParticipacoes(usuario);

		int id = view.solicitarIdParticipacao();

		try {
			boolean cancelado = participacaoModel.cancelarParticipacao(id, usuario);

			if (cancelado) {
				view.exibirMensagem("Participação cancelada com sucesso!");
			} else {
				view.exibirMensagem("Não foi possível cancelar. Verifique se a participação existe, pertence a você e ainda está confirmada.");
			}

		} catch (IOException e) {
			view.exibirMensagem("Erro ao salvar o cancelamento no arquivo.");
		}
	}
}
