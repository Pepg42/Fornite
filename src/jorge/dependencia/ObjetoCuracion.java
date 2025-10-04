package jorge.dependencia;

public class ObjetoCuracion {
    private String nombre;
    private String tipo;
    private int curacion;
    private int cantidadMaxima;
    private int costoCuracion;
    private String rareza;

    public ObjetoCuracion(String nombre, String tipo, int curacion, int cantidadMaxima, int costoCuracion, String rareza) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.curacion = curacion;
        this.cantidadMaxima = cantidadMaxima;
        this.costoCuracion = costoCuracion;
        this.rareza = rareza;
    }
    public String getNombre() {
        return nombre;
    }
    public String getTipo() {
        return tipo;
    }
    public int getCuracion() {
        return curacion;
    }
    public int getCantidadMaxima() {
        return cantidadMaxima;
    }
    public int getCostoCuracion() {
        return costoCuracion;
    }
    public String getRareza() {
        return rareza;
    }
}
