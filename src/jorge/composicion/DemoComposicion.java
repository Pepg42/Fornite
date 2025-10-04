package jorge.composicion;

public class DemoComposicion {
    public static void main(String[] args) {
        apa mapaFortnite = new Mapa("Capitulo 5 - Temporada 4", "Reckless Railways, Fencing Fields, Grand Glacier,Pleasant Piazza, Hazy Hillside, Snooty Steppes ", "8x8", "Grand Glacier, Pleasant Piazza, Hazy Hillside", "Pleasant Piazza", "Pleasant Piazza", 1,9);

        mapaFortnite.colocarMarcador("Tilted Towers");
        mapaFortnite.colocarMarcador("Pleasant Park");
        mapaFortnite.colocarMarcador("Loot Lake");

        mapaFortnite.mostrarMapa();
    }
}
