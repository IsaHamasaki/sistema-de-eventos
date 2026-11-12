package model;

import java.util.ArrayList;
import java.util.List;

public class EventModel {
	private List<Evento> eventos;
	private int proximoId;

	public EventModel() {
		eventos = new ArrayList<>();
		proximoId = 1;
	}

	// CREATE
	public void salvarEvento(Evento evento) {

		evento.setId(proximoId);
		eventos.add(evento);

		proximoId++;
	}

	// READ - listar todos os eventos
	public List<Evento> carregarEventos() {
		return new ArrayList<>(eventos);
	}

	// READ - buscar um evento pelo ID
	public Evento buscarEventoPorId(int id) {

		for (Evento evento : eventos) {

			if (evento.getId() == id) {
				return evento;
			}
		}

		return null;
	}

	// UPDATE
	public boolean atualizarEvento(int id, Evento dadosAtualizados) {

		Evento eventoExistente = buscarEventoPorId(id);

		if (eventoExistente == null) {
			return false;
		}

		eventoExistente.setNome(dadosAtualizados.getNome());
		eventoExistente.setEndereco(dadosAtualizados.getEndereco());
		eventoExistente.setCategoria(dadosAtualizados.getCategoria());
		eventoExistente.setHorario(dadosAtualizados.getHorario());
		eventoExistente.setDescricao(dadosAtualizados.getDescricao());

		return true;
	}

	// DELETE
	public boolean excluirEvento(int id) {

		Evento evento = buscarEventoPorId(id);

		if (evento == null) {
			return false;
		}

		eventos.remove(evento);
		return true;
	}
}
