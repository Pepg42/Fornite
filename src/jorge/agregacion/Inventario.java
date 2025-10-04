package jorge.agregacion;

import java.util.ArrayList;

public class Inventario {
    private ArrayList<Arma> arma;

    public void mostrarInventario(ArrayList<Arma> arma) {
        System.out.println("======Inventario del Jugador=====");
        for (Arma a : arma) {
            System.out.println("-" + a.getNombre() + "\t(" + a.getTipo() + "," + a.getRareza() + ", Municion total:" + a.getMunicionTotal() + ")");
        }
    }
}

