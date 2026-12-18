public class Game {
    public static void iniciar_nivel_facil() {
        Mapa m = new Mapa();
        m.crear_mapa_nivel_low();
        Player.mapa_obj = null;
        Player.cargar_mapa(Mapa.mapa_facil, 0, 2, " - ");
        Player.start_game();
    }

    public static void iniciar_nivel_laberinto() {
        Mapa m = new Mapa();
        m.crear_mapa_nivel_laberinto();
        Player.cargar_mapa(m.mapa, 13, 23, Mapa.CAMINO);
        Player.mapa_obj = m;
        Player.start_game();
    }
}