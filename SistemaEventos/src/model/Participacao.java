package model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Participacao implements Serializable {
	 private static final long serialVersionUID = 1L;
	    // Atributos
	    private int id;
	    private LocalDateTime dataConfirmacao;
	    private StatusParticipacao status;
	    private Usuario usuario;
	    private Evento evento;

	    // Construtor
	    public Participacao(Usuario usuario, Evento evento) {
	        if (usuario == null || evento == null) {
	            throw new IllegalArgumentException("Usuário e evento são obrigatórios.");
	        }
	        this.usuario = usuario;
	        this.evento = evento;

	        // Toda nova participação começa confirmada
	        confirmar();
	    }

	    // Método para confirmar participação
	    public void confirmar() {
	        this.dataConfirmacao = LocalDateTime.now();
	        this.status = StatusParticipacao.CONFIRMADA;
	    }

	    // Método para cancelar participação
	    public void cancelar() {
	        if (this.status == StatusParticipacao.CONFIRMADA) {
	            this.status = StatusParticipacao.CANCELADA;
	        }
	    }

	    // Getters e Setters
	    public int getId() {
	        return id;
	    }

	    public void setId(int id) {
	        this.id = id;
	    }

	    public LocalDateTime getDataConfirmacao() {
	        return dataConfirmacao;
	    }

	    public StatusParticipacao getStatus() {
	        return status;
	    }

	    public Usuario getUsuario() {
	        return usuario;
	    }

	    public Evento getEvento() {
	        return evento;
	    }

	    public void setUsuario(Usuario usuario) {
	        this.usuario = usuario;
	    }

	    public void setEvento(Evento evento) {
	        this.evento = evento;
	    }

	    public void setStatus(StatusParticipacao status) {
	        this.status = status;
	    }
	    
	    // Exibição dos dados da participação
	    @Override
	    public String toString() {
	        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

	        return "\n===== PARTICIPAÇÃO ====="
	                + "\nID: " + id
	                + "\nUsuário: " + usuario.getNome()
	                + "\nEvento: " + evento.getNome()
	                + "\nHorário do evento: "
	                + evento.getHorario().format(formato)
	                + "\nData da confirmação: "
	                + dataConfirmacao.format(formato)
	                + "\nStatus: " + status
	                + "\n-----------------------------";
	    }
}