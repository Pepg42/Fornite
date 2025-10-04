package jorge.asociacion;

import java.util.ArrayList;

public class DemoAsociacion {
    public static void main(String[] args) {
        ArrayList<Jugador> jugadores = new ArrayList<Jugador>();
        jugadores.add(new Jugador("Jorge$",18,3,"Activo",6));
        jugadores.add(new Jugador("AnthoniPapu",14,3,"Activo",5));
        jugadores.add(new Jugador("Sapito3k",11,3,"Derribado",4));
        jugadores.add(new Jugador("Yoramoto",15,3,"Eliminado",8));

        Escuadron escuadra = new Escuadron("Los bolas tristes");

        escuadra.comenzarPartida(jugadores);

    }
}
