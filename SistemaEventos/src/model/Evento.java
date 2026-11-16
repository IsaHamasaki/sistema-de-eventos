package model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Evento implements Serializable {
	private static final long serialVersionUID = 1L;

	private int id;
	private String nome;
	private String endereco;
	private Categoria categoria;
	private LocalDateTime horario;
	private LocalDateTime horarioTermino;
	private String descricao;

	public Evento(String nome, String endereco, Categoria categoria, LocalDateTime horario, LocalDateTime horarioTermino, String descricao) {
		this.nome = nome;
		this.endereco = endereco;
		this.categoria = categoria;
		this.horario = horario;
		this.horarioTermino = horarioTermino;
		this.descricao = descricao;
	}

	public boolean validarDados() {
		return nome != null && !nome.isBlank()
				&& endereco != null && !endereco.isBlank()
				&& categoria != null
				&& horario != null
				&& horarioTermino != null
				&& horarioTermino.isAfter(horario)
				&& descricao != null && !descricao.isBlank();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}

	public LocalDateTime getHorario() {
		return horario;
	}

	public void setHorario(LocalDateTime horario) {
		this.horario = horario;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public LocalDateTime getHorarioTermino() {
	    return horarioTermino;
	}

	public void setHorarioTermino(LocalDateTime horarioTermino) {
	    this.horarioTermino = horarioTermino;
	}
	
	@Override
	public String toString() {
	    DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

	    StatusEvento situacao = verificarStatus();

	    String horarioFim = horarioTermino == null
	            ? "Não informado"
	            : horarioTermino.format(formato);

	    String statusTexto = situacao == null
	            ? "Horário de término pendente"
	            : situacao.toString();

	    return "\n===== EVENTO ====="
	            + "\nID: " + id
	            + "\nNome: " + nome
	            + "\nEndereço: " + endereco
	            + "\nCategoria: " + categoria
	            + "\nInício: " + horario.format(formato)
	            + "\nTérmino: " + horarioFim
	            + "\nDescrição: " + descricao
	            + "\nSituação: " + statusTexto
	            + "\n-----------------------------";
	}

	public StatusEvento verificarStatus() {

		// Eventos antigos podem não possuir horário de término
		if (horario == null || horarioTermino == null) {
			return null;
		}

		LocalDateTime agora = LocalDateTime.now();

		if (agora.isBefore(horario)) {
			return StatusEvento.FUTURO;
		}

		if (agora.isBefore(horarioTermino)) {
			return StatusEvento.EM_ANDAMENTO;
		}

		return StatusEvento.ENCERRADO;
	}
}
