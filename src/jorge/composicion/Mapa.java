package jorge.composicion;

import java.util.ArrayList;

public class Mapa {
    private String nombreMapa;
    private String nombreLugar;
    private String tamaño;
    private ArrayList<String> mapaInteractivo;
    private ZonaSegura zonaSegura;

    public Mapa(String nombreMapa, String nombreLugar, String tamaño, String lugaresPendienteZona, String puntoDeCierreZona, String marcadorSeguraZona, int tiempoReduccionZona, int jugadoresDentroZona) {
        this.nombreMapa = nombreMapa;
        this.nombreLugar = nombreLugar;
        this.tamaño = tamaño;
        this.mapaInteractivo = new  ArrayList<>();
        this.zonaSegura = new ZonaSegura(lugaresPendienteZona, puntoDeCierreZona, marcadorSeguraZona, tiempoReduccionZona,jugadoresDentroZona);

    }
    public String getNombreMapa() {
        return nombreMapa;
    }
    public String getNombreLugar() {
        return nombreLugar;
    }
    public String getTamaño(){
        return tamaño;
    }
    public void colocarMarcador(String poi) {
        mapaInteractivo.add(poi);
    }
    public void mostrarMapa() {
        System.out.println("======Mapa Fortnite======");
        System.out.println("nombre del mapa: " + nombreMapa);
        System.out.println("nombre del lugar: " + nombreLugar);
        System.out.println("tamaño: " + tamaño);
        System.out.println("Punto de interseccion: " );

        for (String poi : mapaInteractivo) {
            System.out.println(" - " + poi);
        }
        zonaSegura.mostrarZonaSegura();
    }
}
