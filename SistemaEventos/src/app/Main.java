package app;

import controller.EventController;
import model.EventModel;
import view.EventView;

public class Main {

	public static void main(String[] args) {
		EventModel model = new EventModel();

        EventView view = new EventView();

        EventController controller =
                new EventController(model, view);

        controller.iniciar();
	}

}
