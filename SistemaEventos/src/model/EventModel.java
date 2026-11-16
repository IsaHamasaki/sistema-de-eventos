package model;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class EventModel {
	private static final String ARQUIVO = "events.data";

	private List<Evento> eventos;
	private int proximoId;

	public EventModel() {
		eventos = carregarDoArquivo();

		// Descobre qual será o próximo ID disponível
		proximoId = calcularProximoId();
	}

	// Create
	public void salvarEvento(Evento evento) throws IOException {
		evento.setId(proximoId);
		eventos.add(evento);

		try {
			salvarNoArquivo();
			proximoId++;

		} catch (IOException e) {
			// Desfaz a inclusão se não conseguir salvar
			eventos.remove(evento);
			evento.setId(0);
			throw e;
		}
	}

	// Read - buscar evento pelo ID
	public Evento buscarEventoPorId(int id) {
		for (Evento evento : eventos) {
			if (evento.getId() == id) {
				return evento;
			}
		}
		return null;
	}

	// Update
	public boolean atualizarEvento(int id, Evento dadosAtualizados)
			throws IOException {
		int indice = -1;

		for (int i = 0; i < eventos.size(); i++) {
			if (eventos.get(i).getId() == id) {
				indice = i;
				break;
			}
		}

		if (indice == -1) {
			return false;
		}

		Evento eventoAntigo = eventos.get(indice);

		// Mantém o ID original do evento
		dadosAtualizados.setId(id);

		// Substitui o evento antigo por todos os novos dados
		eventos.set(indice, dadosAtualizados);

		try {
			salvarNoArquivo();
			return true;

		} catch (IOException e) {
			// Restaura o evento anterior se houver erro
			eventos.set(indice, eventoAntigo);
			throw e;
		}
	}

	// Delete
	public boolean excluirEvento(int id) throws IOException {

		int indice = -1;

		for (int i = 0; i < eventos.size(); i++) {
			if (eventos.get(i).getId() == id) {
				indice = i;
				break;
			}
		}

		if (indice == -1) {
			return false;
		}

		Evento eventoRemovido = eventos.remove(indice);

		try {
			salvarNoArquivo();
			return true;

		} catch (IOException e) {
			// Restaura o evento se houver erro ao salvar
			eventos.add(indice, eventoRemovido);
			throw e;
		}
	}

	// Grava a lista no arquivo
	private void salvarNoArquivo() throws IOException {
		try (ObjectOutputStream saida = new ObjectOutputStream(new FileOutputStream(ARQUIVO))) {
			saida.writeObject(eventos);
		}
	}

	// Read - listar e ordenar os eventos
	public List<Evento> carregarEventos() {
	    List<Evento> eventosOrdenados = new ArrayList<>(eventos);
	    eventosOrdenados.sort((evento1, evento2) -> {
	        StatusEvento status1 = evento1.verificarStatus();
	        StatusEvento status2 = evento2.verificarStatus();

	        // Eventos encerrados aparecem depois
	        int grupo1 = status1 == StatusEvento.ENCERRADO ? 1 : 0;

	        int grupo2 = status2 == StatusEvento.ENCERRADO ? 1 : 0;

	        if (grupo1 != grupo2) {
	            return Integer.compare(grupo1, grupo2);
	        }

	        // Ordena pelo horário de início
	        return evento1.getHorario().compareTo(evento2.getHorario());
	    });

	    return eventosOrdenados;
	}

	// Calcula o próximo ID
	private int calcularProximoId() {
		int maiorId = 0;

		for (Evento evento : eventos) {
			if (evento.getId() > maiorId) {
				maiorId = evento.getId();
			}
		}
		return maiorId + 1;
	}
	
	private List<Evento> carregarDoArquivo() {
	    File arquivo = new File(ARQUIVO);

	    if (!arquivo.exists()) {
	        return new ArrayList<>();
	    }

	    try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(arquivo))) {

	        Object objeto = entrada.readObject();

	        if (objeto instanceof List<?>) {
	            List<Evento> listaCarregada = new ArrayList<>();
	            for (Object item : (List<?>) objeto) {
	                if (item instanceof Evento) {
	                    listaCarregada.add((Evento) item);
	                }
	            }
	            return listaCarregada;
	        }

	        throw new IOException("Formato de arquivo inválido.");

	    } catch (IOException | ClassNotFoundException e) {
	        throw new IllegalStateException("Não foi possível carregar os eventos do arquivo.", e);
	    }
	}
}