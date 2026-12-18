import java.util.Random;
public class Mapa {
    public static final int TAM = 25;
    public static final String PARED   = "▓▓▓";
    public static final String CAMINO  = "   ";
    public static final String JUGADOR = "\uD83E\uDDD9 ";
    public static final String DESTINO = "\uD83C\uDF00 ";
    public static final String MONSTRE = "\uD83C\uDFAD ";
    public static final String COFRE = "\u2728 ";
    public static final String CALAVERA = "\uD83D\uDC80 ";
    int zona_1_x, zona_1_y;
    int zona_2_x, zona_2_y;
    int zona_3_x, zona_3_y;
    int zona_4_x, zona_4_y;
    int zona_5_x, zona_5_y;
    boolean zona_1_viva = true, zona_2_viva = true, zona_3_viva = true, zona_4_viva = true, zona_5_viva = true;

    public static String[][] mapa_facil = new String[5][5];

    public String[][] mapa = new String[TAM][TAM];

    public void crear_mapa_nivel_low() {
        for (int i = 0; i < mapa_facil.length; i++) {
            for (int j = 0; j < mapa_facil[i].length; j++) {
                mapa_facil[i][j] = " - ";
            }
        }
        mapa_facil[0][2] = JUGADOR;
        mapa_facil[4][4] = DESTINO;
        mapa_facil[1][3] = PARED;
        mapa_facil[1][4] = PARED;
        mapa_facil[2][1] = PARED;
        mapa_facil[3][0] = PARED;
        mapa_facil[4][2] = PARED;
    }

    public static void sout_mapa_facil() {
        for (String[] fila : mapa_facil) {
            for (String casilla : fila) {
                System.out.print(casilla);
            }
            System.out.println();
        }
    }

    public void crear_mapa_nivel_laberinto() {
        for (int i = 0; i < mapa.length; i++) {
            for (int j = 0; j < mapa[i].length; j++) {
                mapa[i][j] = CAMINO;
            }
        }

        // Paredes
        crear_paredes();

        // Jugador y destino
        mapa[13][23] = JUGADOR;
        mapa[1][1] = DESTINO;

        // Cofres
        mapa[1][21] = COFRE;
        mapa[15][21] = COFRE;
        mapa[19][7] = COFRE;
        mapa[19][23] = COFRE;

        // Zona de Monstre
        monstre_zona();
    }

    public void matar_monstre(int fx, int fy) {
        if (zona_1_x == fx && zona_1_y == fy) {
            zona_1_viva = false;
        }
        if (zona_2_x == fx && zona_2_y == fy) {
            zona_2_viva = false;
        }
        if (zona_3_x == fx && zona_3_y == fy) {
            zona_3_viva = false;
        }
        if (zona_4_x == fx && zona_4_y == fy) {
            zona_4_viva = false;
        }
        if (zona_5_x == fx && zona_5_y == fy) {
            zona_5_viva = false;
        }
    }

    public void monstre_zona() {
        Random rd = new Random();

        // Borrar los monstruos anteriores
        if (mapa[zona_1_x][zona_1_y].equals(MONSTRE)) {
            mapa[zona_1_x][zona_1_y] = CAMINO;
        }
        if (mapa[zona_2_x][zona_2_y].equals(MONSTRE)) {
            mapa[zona_2_x][zona_2_y] = CAMINO;
        }
        if (mapa[zona_3_x][zona_3_y].equals(MONSTRE)) {
            mapa[zona_3_x][zona_3_y] = CAMINO;
        }
        if (mapa[zona_4_x][zona_4_y].equals(MONSTRE)) {
            mapa[zona_4_x][zona_4_y] = CAMINO;
        }
        if (mapa[zona_5_x][zona_5_y].equals(MONSTRE)) {
            mapa[zona_5_x][zona_5_y] = CAMINO;
        }

        // Zone 1: x=1, y: 6~18
        if (zona_1_viva) {
            do {
                zona_1_x = 1;
                zona_1_y = rd.nextInt(13) + 6;
            } while (!mapa[zona_1_x][zona_1_y].equals(CAMINO));
            mapa[zona_1_x][zona_1_y] = MONSTRE;
        }

        // Zone 2: x: 2~11, y=23
        if (zona_2_viva) {
            do {
                zona_2_x = rd.nextInt(10) + 2;
                zona_2_y = 23;
            } while (!mapa[zona_2_x][zona_2_y].equals(CAMINO));
            mapa[zona_2_x][zona_2_y] = MONSTRE;
        }

        // Zone 3: x=21, y: 3~9
        if (zona_3_viva) {
            do {
                zona_3_x = 21;
                zona_3_y = rd.nextInt(7) + 3;
            } while (!mapa[zona_3_x][zona_3_y].equals(CAMINO));
            mapa[zona_3_x][zona_3_y] = MONSTRE;
        }

        // Zone 4: x: 15~23, y=1
        if (zona_4_viva) {
            do {
                zona_4_x = rd.nextInt(9) + 15;
                zona_4_y = 1;
            } while (!mapa[zona_4_x][zona_4_y].equals(CAMINO));
            mapa[zona_4_x][zona_4_y] = MONSTRE;
        }

        // Zone 5: x: 17~23, y=17
        if (zona_5_viva) {
            do {
                zona_5_x = rd.nextInt(7) + 17;
                zona_5_y = 17;
            } while (!mapa[zona_5_x][zona_5_y].equals(CAMINO));
            mapa[zona_5_x][zona_5_y] = MONSTRE;
        }
    }

    public void crear_paredes() {
        String[] dibujo = {
                "#########################",
                "#   #               #   #",
                "### ##### ##### ### ### #",
                "# #     # #   #   #   # #",
                "# ##### # # ##### ### # #",
                "#     # #   #   # # # # #",
                "### ### ### # # # # # # #",
                "#   #   #   # #   # #   #",
                "# ### ### ### ##### ### #",
                "#   #   #   #   # #   # #",
                "# # ### ### ### # # # # #",
                "# # #   #     # #   #   #",
                "# # # ####### # ### #####",
                "# # # #   #   #   #     #",
                "### # # # ####### ##### #",
                "#   # # #   #     #   # #",
                "# # # # ### # ##### ### #",
                "# # #   #   #   #       #",
                "# # ##### ##### # #######",
                "# #     # #     # #   # #",
                "# ####### # ##### # # # #",
                "# #       # #   # # # # #",
                "# # ####### # # # # # # #",
                "#           # #     #   #",
                "#########################"
        };
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if (dibujo[i].charAt(j) == '#') {
                    mapa[i][j] = PARED;
                }
            }
        }
    }

    public void imprimir_mapa() {
        for (int i = 0; i < mapa.length; i++) {
            for (int j = 0; j < mapa[i].length; j++) {
                System.out.print(mapa[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Mapa m = new Mapa();
        m.crear_mapa_nivel_laberinto();
        m.imprimir_mapa();
    }
}