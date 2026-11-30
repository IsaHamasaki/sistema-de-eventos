package model;

import java.io.Serializable;

public abstract class Pessoa implements Serializable {
	private static final long serialVersionUID = 1L;

	private int id;
	private String nome;
	private String email;
	private String telefone;
	private String senha;

	// Construtor
	public Pessoa(String nome, String email, String telefone, String senha) {
		this.nome = nome;
		this.email = email;
		this.telefone = telefone;
		this.senha = senha;
	}

	// Método para verificar os dados comuns
	protected boolean validarDadosComuns() {
		return nome != null && !nome.isBlank()
				&& validarEmail()
				&& validarTelefone()
				&& senha != null && !senha.isBlank();
	}

	// Verifica o formato do e-mail
	private boolean validarEmail() {
		if (email == null || email.isBlank()) {
			return false;
		}

		String formatoEmail = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
		return email.matches(formatoEmail);
	}

	// Verifica a quantidade de números do telefone
	private boolean validarTelefone() {
		if (telefone == null || telefone.isBlank()) {
			return false;
		}

		// Remove espaços, parênteses, traços e outros caracteres
		String numeros = telefone.replaceAll("\\D", "");

		// DDD + telefone fixo ou celular no Brasil
		return numeros.length() == 10 || numeros.length() == 11;
	}

	// Método para verificar o login
	public boolean realizarLogin(String emailInformado,
			String senhaInformada) {
		return email != null
				&& senha != null
				&& emailInformado != null
				&& senhaInformada != null
				&& email.equalsIgnoreCase(emailInformado.trim())
				&& senha.equals(senhaInformada);
	}

	// Métodos abstratos
	public abstract boolean validarDados();

	public abstract void exibirDados();

	// Getters e Setters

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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}
}
