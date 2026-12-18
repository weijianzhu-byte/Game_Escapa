import java.util.ArrayList;

public class Inventario {
    public ArrayList<String> player_inventario = new ArrayList<>();

    public void sout_inventario() {
        if (player_inventario.isEmpty()) {
            System.out.println("No tienes item");
            return;
        }
        for (int i = 0; i < player_inventario.size(); i++) {
            System.out.println((i + 1) + ": " + player_inventario.get(i));
        }
    }

    public void open_iventario() {
        sout_inventario();
    }
}