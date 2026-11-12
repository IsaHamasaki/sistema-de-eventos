package controller;

import model.EventModel;
import model.Evento;
import view.EventView;

public class EventController {
	private EventModel model;
	private EventView view;

	public EventController(EventModel model, EventView view) {
		this.model = model;
		this.view = view;
	}

	// Executa o menu principal
	public void iniciar() {

		int opcao;

		do {

			opcao = view.exibirMenu();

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
				view.exibirMensagem("Sistema encerrado.");
				break;
			}

		} while (opcao != 0);
	}

	// CREATE
	public void cadastrarEvento() {

		Evento evento = view.solicitarDadosEvento();

		if (evento.validarDados()) {

			model.salvarEvento(evento);

			view.exibirMensagem("Evento cadastrado com sucesso!");

		} else {

			view.exibirMensagem("Não foi possível cadastrar o evento.");
		}
	}

	// READ
	public void consultarEventos() {

		view.exibirEventos(model.carregarEventos());
	}

	// UPDATE
	public void alterarEvento() {

		int id = view.solicitarId();

		Evento eventoExistente = model.buscarEventoPorId(id);

		if (eventoExistente == null) {

			view.exibirMensagem("Evento não encontrado.");
			return;
		}

		view.exibirMensagem("\nInforme os novos dados do evento:");

		Evento dadosAtualizados = view.solicitarDadosEvento();

		boolean atualizado = model.atualizarEvento(id, dadosAtualizados);

		if (atualizado) {
			view.exibirMensagem("Evento alterado com sucesso!");
		} else {
			view.exibirMensagem("Não foi possível alterar o evento.");
		}
	}

	// DELETE
	public void excluirEvento() {

		int id = view.solicitarId();

		Evento evento = model.buscarEventoPorId(id);

		if (evento == null) {

			view.exibirMensagem("Evento não encontrado.");
			return;
		}

		view.exibirMensagem("\nEvento selecionado: ");
		System.out.println(evento);

		if (view.confirmarExclusao()) {

			boolean excluido = model.excluirEvento(id);

			if (excluido) {
				view.exibirMensagem("Evento excluído com sucesso!");
			} else {
				view.exibirMensagem("Não foi possível excluir o evento.");
			}

		} else {

			view.exibirMensagem("Exclusão cancelada.");
		}
	}
}
