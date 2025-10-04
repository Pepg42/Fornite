package jorge.dependencia;

import java.util.ArrayList;

public class Jugador {
    private String nombreJugador;
    private int nivel;
    private int kills;
    private int salud;
    private int escudo;
    private String estado;
    private ArrayList<ObjetoCuracion> inventario;

    public Jugador(String nombreJugador, int nivel, int kills, int salud, int escudo, String estado ) {
        this.nombreJugador = nombreJugador;
        this.nivel = nivel;
        this.kills = kills;
        this.salud = 100;
        this.escudo = 0;
        this.estado = estado;
        this.inventario = new ArrayList<>();
    }
    public void usarObjetoCuracion(ObjetoCuracion objetoCuracion) {
        System.out.println("Nombre del objeto: " + objetoCuracion.getNombre() + "\tTipo: " + objetoCuracion.getTipo());
        if(objetoCuracion.getTipo().equalsIgnoreCase("Salus")) {
            salud += objetoCuracion.getCuracion();
            if(salud > 100) salud = 100;
            System.out.println("Salud ahora: " + salud);
        }else if(objetoCuracion.getTipo().equalsIgnoreCase("Escudo")) {
            escudo += objetoCuracion.getCuracion();
            if(escudo > 100) escudo = 100;
            System.out.println("Escudo ahora: " + escudo);
        }
        System.out.println("Cantidad de curaciones: " + objetoCuracion.getCuracion() + "\tCosto: " + objetoCuracion.getCostoCuracion());
    }
    public void mostrarEstado() {
        System.out.println("Nombre: " + nombreJugador);
        System.out.println("nivel: " + nivel);
        System.out.println("Kills: " + kills);
        System.out.println("Salud: " + salud);
        System.out.println("Escudo: " + escudo);
        System.out.println("Estado: " + estado);
    }
}
