package jorge.composicion;

public class ZonaSegura {
    private String lugaresPendiente;
    private String pundoDeCierre;
    private String marcadorSegura;
    private int tiempoReduccion;
    private int jugadoresDentro;

    public ZonaSegura(String lugaresPendiente, String pundoDeCierre, String marcadorSegura, int tiempoReduccion, int jugadoresDentro) {
        this.lugaresPendiente = lugaresPendiente;
        this.pundoDeCierre = pundoDeCierre;
        this.marcadorSegura = marcadorSegura;
        this.tiempoReduccion = tiempoReduccion;
        this.jugadoresDentro = jugadoresDentro;
    }
    public String getLugaresPendiente() {
        return lugaresPendiente;
    }
    public String getPuntoDeCierre() {
        return pundoDeCierre;
    }
    public String getMarcadorSegura() {
        return marcadorSegura;
    }
    public int getTiempoReduccion() {
        return tiempoReduccion;
    }
    public int getJugadoresDentro() {
        return jugadoresDentro;
    }
    public void mostrarZonaSegura() {
        System.out.println("======Zona Segura=====");
        System.out.println("Lugares disponibles: " + lugaresPendiente);
        System.out.println("Pundo de cierre: " + pundoDeCierre);
        System.out.println("Insertando marcador :  " + marcadorSegura);
        System.out.println("Tiempo reduccion: " + tiempoReduccion + " minuto ");
        System.out.println("Jugadores dentro: " + jugadoresDentro);
    }
}
