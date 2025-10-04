package jorge.asociacion;

public class Jugador {
    private String nombreJugador;
    private int nivel;
    private int temporada;
    private String estado;
    private int kills;
    public Jugador(String nombreJugador, int nivel, int temporada, String estado, int kills) {
        this.nombreJugador = nombreJugador;
        this.nivel = nivel;
        this.temporada = temporada;
        this.estado = estado;
        this.kills = kills;
    }
    public void eliminar(){
        this.kills++;
    }
    public String getNombreJugador() {
        return nombreJugador;
    }
    public int getNivel() {
        return nivel;
    }
    public int getTemporada() {
        return temporada;
    }
    public String getEstado() {
        return estado;
    }
    public int getKills() {
        return kills;
    }
    public void mostrarEquipo(){
        System.out.println("Nombre: " + nombreJugador);
        System.out.println("Nivel: " + nivel);
        System.out.println("Temporada: " + temporada);
        System.out.println("Estado: " + estado);
        System.out.println("Kills: " + kills);
    }
}
