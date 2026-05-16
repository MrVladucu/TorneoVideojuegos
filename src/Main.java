import servicio.TorneoService;
import ui.Menu;


public class Main {

    public static void main(String[] args) {
        TorneoService servicio = new TorneoService();
        Menu menu = new Menu(servicio);
        menu.iniciar();
    }
}
