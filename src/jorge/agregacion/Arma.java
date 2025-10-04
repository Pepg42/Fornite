package jorge.agregacion;

public class Arma {
    private String nombre;
    private String tipo;
    private String rareza;
    private int municionTotal;

    public Arma(String nombre, String tipo, String rareza, int municionTotal) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.rareza = rareza;
        this.municionTotal = municionTotal;
    }
    public String getNombre() {
        return nombre;
    }
    public String getTipo() {
        return tipo;
    }
    public String getRareza() {
        return rareza;
    }
    public int getMunicionTotal() {
        return municionTotal;
    }
    public void mostrarArma(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Tipo: " + tipo);
        System.out.println("Rareza: " + rareza);
        System.out.println("Municion Total: " + municionTotal);
    }
}
