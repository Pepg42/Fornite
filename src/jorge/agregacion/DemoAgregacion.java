package jorge.agregacion;

import java.util.ArrayList;

public class DemoAgregacion {
    public static void main(String[] args) {
        ArrayList<Arma> arma = new ArrayList<Arma>();
        arma.add(new Arma("Rifle de asalto","rifle de asalto","Epico",880));
        arma.add(new Arma("Rifle MK-Seven","rifle de asalto","Legendario",600));
        arma.add(new Arma("Escopeta tactica","escopeta","Poco comun",300));

        Inventario i = new Inventario();
        i.mostrarInventario(arma);

    }
}
