package model;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ParticipacaoModel {
	 private static final String ARQUIVO = "participacoes.data";
	    private List<Participacao> participacoes;
	    private int proximoId;
	    private EventModel eventModel;
	    private PessoaModel pessoaModel;

	    // Construtor
	    public ParticipacaoModel(EventModel eventModel, PessoaModel pessoaModel) {
	        this.eventModel = eventModel;
	        this.pessoaModel = pessoaModel;

	        participacoes = carregarDoArquivo();
	        associarObjetos();
	        proximoId = calcularProximoId();
	    }

	    // Create - confirmar participação
	    public boolean confirmarParticipacao(Usuario usuario, Evento evento)
	            throws IOException {
	        if (usuario == null || evento == null) {
	            return false;
	        }

	        // Verifica se o usuário está cadastrado
	        Pessoa pessoaRegistrada = pessoaModel.buscarPorId(usuario.getId());

	        if (!(pessoaRegistrada instanceof Usuario)) {
	            return false;
	        }

	        // Recupera o evento cadastrado
	        Evento eventoRegistrado = eventModel.buscarEventoPorId(evento.getId());

	        if (eventoRegistrado == null) {
	            return false;
	        }

	        // Não permite confirmar eventos que já começaram
	        if (eventoRegistrado.getHorario() == null || !eventoRegistrado.getHorario().isAfter(LocalDateTime.now())) {
	            return false;
	        }

	        // Impede participação confirmada duplicada
	        if (possuiParticipacaoConfirmada(usuario.getId(), evento.getId())) {
	            return false;
	        }

	        // Cria uma nova participação
	        Participacao participacao = new Participacao((Usuario) pessoaRegistrada, eventoRegistrado);

	        participacao.setId(proximoId);

	        participacoes.add(participacao);

	        try {
	            salvarNoArquivo();
	            proximoId++;
	            return true;

	        } catch (IOException e) {
	            participacoes.remove(participacao);
	            participacao.setId(0);
	            throw e;
	        }
	    }

	    // Read - verificar participação ativa
	    public boolean possuiParticipacaoConfirmada(int idUsuario, int idEvento) {
	        for (Participacao participacao : participacoes) {
	            if (participacao.getUsuario().getId() == idUsuario
	                    && participacao.getEvento().getId() == idEvento
	                    && participacao.getStatus()
	                    == StatusParticipacao.CONFIRMADA) {
	                return true;
	            }
	        }
	        return false;
	    }

	    // Read - listar participações de um usuário
	    public List<Participacao> listarParticipacoesUsuario(Usuario usuario) {
	        List<Participacao> resultado = new ArrayList<>();

	        if (usuario == null) {
	            return resultado;
	        }

	        for (Participacao participacao : participacoes) {
	            if (participacao.getUsuario().getId() == usuario.getId()) {
	                resultado.add(participacao);
	            }
	        }
	        return resultado;
	    }

	    // Read - buscar participação pelo ID
	    public Participacao buscarParticipacao(int id) {
	        for (Participacao participacao : participacoes) {

	            if (participacao.getId() == id) {
	                return participacao;
	            }
	        }
	        return null;
	    }

	    // Update - cancelar participação
	    public boolean cancelarParticipacao(int id, Usuario usuario)
	            throws IOException {
	        Participacao participacao = buscarParticipacao(id);

	        if (participacao == null || usuario == null) {
	            return false;
	        }

	        // Verifica se a participação pertence ao usuário logado
	        if (participacao.getUsuario().getId() != usuario.getId()) {
	            return false;
	        }

	        // Só permite cancelar participações confirmadas
	        if (participacao.getStatus() != StatusParticipacao.CONFIRMADA) {
	            return false;
	        }

	        participacao.cancelar();

	        try {
	            salvarNoArquivo();
	            return true;

	        } catch (IOException e) {
	            // Restaura o status se houver erro ao gravar
	            participacao.setStatus(StatusParticipacao.CONFIRMADA);
	            throw e;
	        }
	    }

	    // Salvar participações no arquivo
	    private void salvarNoArquivo() throws IOException {
	        try (ObjectOutputStream saida = new ObjectOutputStream(new FileOutputStream(ARQUIVO))) {
	            saida.writeObject(participacoes);
	        }
	    }

	    // Carregar participações do arquivo
	    private List<Participacao> carregarDoArquivo() {
	        File arquivo = new File(ARQUIVO);

	        if (!arquivo.exists()) {
	            return new ArrayList<>();
	        }

	        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(arquivo))) {

	            Object objeto = entrada.readObject();

	            if (objeto instanceof List<?>) {
	                List<Participacao> listaCarregada = new ArrayList<>();

	                for (Object item : (List<?>) objeto) {
	                    if (item instanceof Participacao) {
	                        listaCarregada.add((Participacao) item);
	                    }
	                }
	                return listaCarregada;
	            }
	            throw new IOException("Formato de arquivo inválido.");

	        } catch (IOException | ClassNotFoundException e) {
	            throw new IllegalStateException("Não foi possível carregar as participações.", e);
	        }
	    }

	    // Relacionar novamente os usuários e eventos carregados
	    private void associarObjetos() {
	        for (Participacao participacao : participacoes) {
	            Usuario usuarioAntigo = participacao.getUsuario();

	            Evento eventoAntigo = participacao.getEvento();

	            if (usuarioAntigo != null) {
	                Pessoa pessoaAtual =pessoaModel.buscarPorId(usuarioAntigo.getId());

	                if (pessoaAtual instanceof Usuario) {
	                    participacao.setUsuario((Usuario) pessoaAtual);
	                }
	            }

	            if (eventoAntigo != null) {
	                Evento eventoAtual = eventModel.buscarEventoPorId(eventoAntigo.getId());

	                if (eventoAtual != null) {
	                    participacao.setEvento(eventoAtual);
	                }
	            }
	        }
	    }

	    // Calcular próximo ID disponível
	    private int calcularProximoId() {
	        int maiorId = 0;

	        for (Participacao participacao : participacoes) {
	            if (participacao.getId() > maiorId) {
	                maiorId = participacao.getId();
	            }
	        }
	        return maiorId + 1;
	    }
	}