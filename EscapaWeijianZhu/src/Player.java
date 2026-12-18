import java.util.Scanner;

public class Player {
    static Scanner input = new Scanner(System.in);
    static Item item = new Item();
    static String[][] mapa;
    static String camino;
    static int x;
    static int y;
    static Mapa mapa_obj = null;
    static boolean perdido = false;
    static int paso_muro = 0;
    static boolean sobre_pared = false;

    public static void cargar_mapa(String[][] m, int inicioX, int inicioY, String simboloCamino) {
        mapa = m;
        x = inicioX;
        y = inicioY;
        camino = simboloCamino;
        perdido = false;
        paso_muro = 0;
        sobre_pared = false;
    }

    public static void imprimir() {
        for (String[] fila : mapa) {
            for (String casilla : fila) {
                System.out.print(casilla);
            }
            System.out.println();
        }
    }

    public static boolean preguntar_cofre() {
        while (true) {
            System.out.println("Has encontrado un cofre. Quieres abrirlo? (si/no)");
            String respuesta = input.next().trim();
            if (respuesta.equalsIgnoreCase("si")) {
                return true;
            } else if (respuesta.equalsIgnoreCase("no")) {
                return false;
            }
            System.out.println("Escribe si o no.");
        }
    }

    public static void abrir_inventario() {
        item.inventario.open_iventario();
        if (!item.inventario.player_inventario.isEmpty()) {
            item.usar_iteam();
        }
    }

    public static boolean moure(int nx, int ny) {
        boolean monstre = paso_muro > 0 || sobre_pared;

        if (nx < 0 || nx >= mapa.length || ny < 0 || ny >= mapa[0].length) {
            System.out.println("No puedes salir del mapa.");
            return false;
        }
        // Pared: solo se puede pasar con 🃟
        if (mapa[nx][ny].equals(Mapa.PARED) && !monstre) {
            System.out.println("Hay un obstáculo.");
            return false;
        }
        // Monstruo
        if (mapa[nx][ny].equals(Mapa.MONSTRE)) {
            if (!monstre) {
                System.out.println("Un monstruo te ha atrapado!");
                mapa[nx][ny] = camino;
                mapa[x][y] = Mapa.MONSTRE;
                perdido = true;
                return false;
            }
            System.out.println("Has matado al monstruo!");
            if (mapa_obj != null) {
                mapa_obj.matar_monstre(nx, ny);
            }
            mapa[nx][ny] = camino;
        }
        // Cofre
        if (mapa[nx][ny].equals(Mapa.COFRE)) {
            if (!preguntar_cofre()) {
                System.out.println("Vuelves atrás.");
                return false;
            }
            String icono = item.get_item();
            if (perdido) {
                return false;
            }
            System.out.println("Has conseguido el item: " + icono);
        }
        boolean win = mapa[nx][ny].equals(Mapa.DESTINO);
        boolean entra_pared = mapa[nx][ny].equals(Mapa.PARED);

        // Dejar la casilla actual: si era una pared, se vuelve a rellenar
        if (sobre_pared) {
            mapa[x][y] = Mapa.PARED;
        } else {
            mapa[x][y] = camino;
        }
        sobre_pared = entra_pared;
        x = nx;
        y = ny;
        mapa[x][y] = Mapa.JUGADOR;

        if (paso_muro > 0) {
            paso_muro--;
        }
        if (mapa_obj != null) {
            mapa_obj.monstre_zona();
        }
        return win;
    }

    public static boolean a_dalt()     { return moure(x - 1, y); }
    public static boolean a_baix()     { return moure(x + 1, y); }
    public static boolean a_esquerra() { return moure(x, y - 1); }
    public static boolean a_dreta()    { return moure(x, y + 1); }

    public static void start_game() {
        boolean guanyat = false;
        System.out.println("Controles: w/a/s/d = mover, i = abrir inventario, g = descripción de items");
        imprimir();
        while (!guanyat && !perdido) {
            char move = input.next().charAt(0);
            switch (move) {
                case 'w' -> guanyat = a_dalt();
                case 's' -> guanyat = a_baix();
                case 'a' -> guanyat = a_esquerra();
                case 'd' -> guanyat = a_dreta();
                case 'i' -> abrir_inventario();
                case 'g' -> item.get_desctiption_item();
                default -> System.out.println("Usa w, a, s, d, i, g");
            }
            imprimir();
        }
        if (guanyat) {
            System.out.println("Has escapado!!!");
        } else {
            System.out.println("Game over...");
        }
    }
}