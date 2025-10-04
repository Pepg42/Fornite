package jorge.dependencia;

public class DemoDependencia {
    public static void main(String[] args) {
        Jugador j1 = new Jugador("Jorge",20,12,32, 30, " Activo");

        ObjetoCuracion botequin = new ObjetoCuracion("Botequin", "Salud",100,5,100,"Comun");
        ObjetoCuracion miniEscudo = new ObjetoCuracion("Mini escudo", "Escudo", 25, 2,120,"Comun");

        j1.mostrarEstado();

        j1.usarObjetoCuracion(botequin);
        j1.usarObjetoCuracion(miniEscudo);

        j1.mostrarEstado();

    }
}
