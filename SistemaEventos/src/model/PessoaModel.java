package model;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PessoaModel {
	private static final String ARQUIVO = "pessoas.data";
	private List<Pessoa> pessoas;
	private int proximoId;

	// Construtor
	public PessoaModel() {
		pessoas = carregarDoArquivo();
		proximoId = calcularProximoId();
	}

	// Create - cadastrar pessoa
	public boolean cadastrarPessoa(Pessoa pessoa)
			throws IOException {

		if (pessoa == null || !pessoa.validarDados()) {
			return false;
		}

		// Verifica se o e-mail já está cadastrado
		if (buscarPorEmail(pessoa.getEmail()) != null) {
			return false;
		}

		pessoa.setId(proximoId);
		pessoas.add(pessoa);

		try {
			salvarNoArquivo();
			proximoId++;
			return true;

		} catch (IOException e) {
			// Desfaz o cadastro caso ocorra um erro
			pessoas.remove(pessoa);
			pessoa.setId(0);
			throw e;
		}
	}

	// Read - buscar pessoa pelo e-mail
	public Pessoa buscarPorEmail(String email) {
		if (email == null) {
			return null;
		}

		for (Pessoa pessoa : pessoas) {
			if (pessoa.getEmail().equalsIgnoreCase(email.trim())) {
				return pessoa;
			}
		}

		return null;
	}

	// Verifica as credenciais do login
	public Pessoa autenticar(String email, String senha) {
		Pessoa pessoa = buscarPorEmail(email);

		if (pessoa != null &&
				pessoa.realizarLogin(email, senha)) {
			return pessoa;
		}

		return null;
	}

	// Salva os cadastros no arquivo
	private void salvarNoArquivo() throws IOException {

		try (ObjectOutputStream saida = new ObjectOutputStream(new FileOutputStream(ARQUIVO))) {
			saida.writeObject(pessoas);
		}
	}

	// Carrega os cadastros do arquivo
	private List<Pessoa> carregarDoArquivo() {
		File arquivo = new File(ARQUIVO);

		if (!arquivo.exists()) {
			return new ArrayList<>();
		}

		try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(arquivo))) {
			Object objeto = entrada.readObject();

			if (objeto instanceof List<?>) {
				List<Pessoa> listaCarregada = new ArrayList<>();

				for (Object item : (List<?>) objeto) {
					if (item instanceof Usuario || item instanceof Organizador) {
						listaCarregada.add((Pessoa) item);
					}
				}
				return listaCarregada;
			}
			throw new IOException("Formato de arquivo inválido.");

		} catch (IOException | ClassNotFoundException e) {
			throw new IllegalStateException("Não foi possível carregar os cadastros.", e);
		}
	}

	// Calcula o próximo ID disponível
	private int calcularProximoId() {
		int maiorId = 0;

		for (Pessoa pessoa : pessoas) {
			if (pessoa.getId() > maiorId) {
				maiorId = pessoa.getId();
			}
		}

		return maiorId + 1;
	}
	
	// Read - buscar pessoa pelo ID
	public Pessoa buscarPorId(int id) {
	    for (Pessoa pessoa : pessoas) {
	        if (pessoa.getId() == id) {
	            return pessoa;
	        }
	    }
	    return null;
	}
}