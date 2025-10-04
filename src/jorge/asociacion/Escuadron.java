package jorge.asociacion;

import java.util.ArrayList;

public class Escuadron {
    private String nombreEscuadra;
    private ArrayList<Jugador> jugadores;
    private int totalKills;
    private String estado;
    public Escuadron(String nombreEscuadra) {
        this.nombreEscuadra = nombreEscuadra;
        this.jugadores = new ArrayList<>();
        this.totalKills = 0;
        this.estado = "Escuadron";
    }
    public void comenzarPartida(ArrayList<Jugador> jugadores) {
        System.out.println("======Escuadron======");
        System.out.println("Nombre de la escuadra: " + nombreEscuadra);
        for (Jugador j : jugadores) {
            System.out.println("- " + j.getNombreJugador() + "\tNivel: " + j.getNivel() + "\tTemporada: " + j.getTemporada() + "\n Estado: " + j.getEstado() + "\tKills: " + j.getKills() );
        }
    }
}
