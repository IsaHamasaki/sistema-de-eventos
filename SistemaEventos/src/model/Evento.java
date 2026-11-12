package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Evento {
	private int id;
	private String nome;
	private String endereco;
	private Categoria categoria;
	private LocalDateTime horario;
	private String descricao;

	public Evento(String nome, String endereco,
			Categoria categoria, LocalDateTime horario,
			String descricao) {

		this.nome = nome;
		this.endereco = endereco;
		this.categoria = categoria;
		this.horario = horario;
		this.descricao = descricao;
	}

	public boolean validarDados() {
		return nome != null && !nome.isBlank()
				&& endereco != null && !endereco.isBlank()
				&& categoria != null
				&& horario != null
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

	@Override
	public String toString() {

		DateTimeFormatter formato =
				DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

		return "\nID: " + id
				+ "\nNome: " + nome
				+ "\nEndereço: " + endereco
				+ "\nCategoria: " + categoria
				+ "\nHorário: " + horario.format(formato)
				+ "\nDescrição: " + descricao
				+ "\n-----------------------------";
	}
}
