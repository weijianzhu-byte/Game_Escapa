import java.util.ArrayList;
import java.util.Random;

public class Item {
    Inventario inventario = new Inventario();
    public static Random random = new Random();
    String item_icon = "";
    String Comodin = "\uD83C\uDCCF";
    String Comodin_blanco = "\uD83C\uDCDF";
    String Picas = "♠";
    String Corazones = "♥";
    String Diamantes = "♦";
    String Treboles = "♣";

    public String get_item() {
        int item_num = random.nextInt(100) + 1;
        if (item_num == 100) {
            this.item_icon = Comodin;
        } else if (item_num == 99) {
            this.item_icon = Comodin_blanco;
        } else if (item_num >= 1 && item_num <= 10) {
            this.item_icon = Picas;
        } else if (item_num >= 11 && item_num <= 20) {
            this.item_icon = Corazones;
        } else if (item_num >= 21 && item_num <= 50) {
            this.item_icon = Diamantes;
        } else if (item_num >= 51 && item_num <= 70) {
            this.item_icon = Treboles;
        } else {
            System.out.println("El cofre estaba maldito!");
            Player.mapa[Player.x][Player.y] = Mapa.CALAVERA;
            Player.perdido = true;
            return "";
        }
        inventario.player_inventario.add(this.item_icon);
        return this.item_icon;
    }

    public void get_desctiption_item() {
        System.out.println("""
                🃏:Todos los efectos
                🃟:Diez desplazamientos invencibles a través de muros
                ♠:Destruir todas las paredes en los ejes X
                ♥:Destruir todas las paredes en los ejes Y
                ♦:Destruir los obstáculos circundantes
                ♣:Eliminar los enemigos circundantes
                """);
    }

    public void Comodin() {
        //🃏:Todos los efectos
        Comodin_blanco();
        Picas();
        Corazones();
        Diamantes();
        Treboles();
    }

    public void Comodin_blanco() {
        //🃟:Diez desplazamientos invencibles a través de muros
        Player.paso_muro = 10;
    }

    public void Picas() {
        //♠:Destruir todas las paredes en los ejes X
        for (int i = 1; i < 24; i++) {
            if (Player.mapa[Player.x][i].equals(Mapa.JUGADOR) || Player.mapa[Player.x][i].equals(Mapa.DESTINO)) {
                continue;
            }
            if (Player.mapa[Player.x][i].equals(Mapa.PARED)) {
                Player.mapa[Player.x][i] = Mapa.CAMINO;
            }
        }
    }

    public void Corazones() {
        //♥:Destruir todas las paredes en los ejes Y
        for (int i = 1; i < 24; i++) {
            if (Player.mapa[i][Player.y].equals(Mapa.JUGADOR) || Player.mapa[i][Player.y].equals(Mapa.DESTINO)) {
                continue;
            }
            if (Player.mapa[i][Player.y].equals(Mapa.PARED)) {
                Player.mapa[i][Player.y] = Mapa.CAMINO;
            }
        }
    }

    public void Diamantes() {
        //♦:Destruir los obstáculos circundantes
        for (int j = -1; j <= 1; j++) {
            for (int k = -1; k <= 1; k++) {
                int fx = Player.x + j;
                int fy = Player.y + k;
                if (fx < 1 || fx >= Player.mapa.length - 1 || fy < 1 || fy >= Player.mapa[0].length - 1) {
                    continue;
                }
                if (Player.mapa[fx][fy].equals(Mapa.PARED)) {
                    Player.mapa[fx][fy] = Mapa.CAMINO;
                }
            }
        }
    }

    public void Treboles() {
        //♣:Eliminar los enemigos circundantes
        for (int l = -1; l <= 1; l++) {
            for (int m = -1; m <= 1; m++) {
                int fx = Player.x + l;
                int fy = Player.y + m;
                if (fx < 0 || fx >= Player.mapa.length || fy < 0 || fy >= Player.mapa[0].length) {
                    continue;
                }
                if (Player.mapa[fx][fy].equals(Mapa.MONSTRE)) {
                    Player.mapa[fx][fy] = Mapa.CAMINO;
                    if (Player.mapa_obj != null) {
                        Player.mapa_obj.matar_monstre(fx, fy);
                    }
                }
            }
        }
    }

    public void usar_iteam() {
        ArrayList<String> lista = inventario.player_inventario;
        if (lista.isEmpty()) {
            System.out.println("No tienes item");
            return;
        }
        System.out.println("Selecciona un item (0 para cerrar)");
        int num_item;
        try {
            num_item = Integer.parseInt(Player.input.next().trim());
        } catch (NumberFormatException e) {
            System.out.println("Número no válido");
            return;
        }
        if (num_item == 0) {
            return;
        }
        if (num_item < 1 || num_item > lista.size()) {
            System.out.println("no tienes item en " + num_item);
            return;
        }
        String elegido = lista.get(num_item - 1);
        System.out.println("Quieres usar el item : " + elegido + " ? (si/no)");
        String s_n = Player.input.next().trim();
        if (s_n.equalsIgnoreCase("si")) {
            if (elegido.equals(Comodin)) {
                Comodin();
            } else if (elegido.equals(Comodin_blanco)) {
                Comodin_blanco();
            } else if (elegido.equals(Picas)) {
                Picas();
            } else if (elegido.equals(Corazones)) {
                Corazones();
            } else if (elegido.equals(Diamantes)) {
                Diamantes();
            } else if (elegido.equals(Treboles)) {
                Treboles();
            }
            lista.remove(num_item - 1);
        } else {
            System.out.println("Cancelar uso");
        }
    }
}