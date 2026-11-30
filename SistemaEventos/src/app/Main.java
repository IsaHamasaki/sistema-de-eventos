package app;

import controller.EventController;
import model.EventModel;
import model.ParticipacaoModel;
import model.PessoaModel;
import view.EventView;

public class Main {

	public static void main(String[] args) {

		try {
			// Inicializa os Models
			EventModel eventModel = new EventModel();
			PessoaModel pessoaModel = new PessoaModel();
			ParticipacaoModel participacaoModel = new ParticipacaoModel(eventModel, pessoaModel);

			// Inicializa a View
			EventView view = new EventView();

			// Inicializa o Controller
			EventController controller = new EventController(eventModel, pessoaModel, participacaoModel, view);

			// Inicia o sistema
			controller.iniciar();
		} 
		
		catch (IllegalStateException e) {

		    System.out.println(e.getMessage());

		    System.out.println("\nDetalhes do erro:");

		    e.printStackTrace();
		}
	}
}