import java.util.Scanner;

public class MenuJugador {
    private final Scanner sc = new Scanner(System.in);

    public void iniciar() {
        System.out.println("=== GUILD QUEST STUDIOS - CREADOR DE PERSONAJES ===");

        Personaje personaje = seleccionarPersonaje();
        System.out.println("\n--- Personaje CREADO ---");
        personaje.mostrarInfo();

        FabricaEquipamiento fabrica = seleccionarEquipamiento();
        new EquipadorPersonaje().equipar(personaje, fabrica);

        combatePrueba(personaje);
    }

    private Personaje seleccionarPersonaje() {
        System.out.println("\nSelecciona tu clase:");
        System.out.println("  1. Guerrero (Fuerza bruta)");
        System.out.println("  2. Mago     (Poder arcano)");
        System.out.println("  3. Arquero  (Precisión letal)");
        int op = leerOpcion(1, 3);

        FabricaPersonajes fab = switch (op) {
            case 1 -> new FabricaGuerrero();
            case 2 -> new FabricaMago();
            default -> new FabricaArquero();
        };
        String clase = switch (op) { case 1 -> "guerrero"; case 2 -> "mago"; default -> "arquero"; };
        System.out.print("Ingresa el nombre de tu " + clase + ": ");
        String nombre = sc.nextLine().trim();
        return fab.crearPersonaje(nombre.isEmpty() ? "Héroe" : nombre);
    }

    private FabricaEquipamiento seleccionarEquipamiento() {
        System.out.println("\nSelecciona tu estilo de equipamiento:");
        System.out.println("  1. Vikingo   (+15 Fuerza)");
        System.out.println("  2. Élfico    (+20 Puntería)");
        System.out.println("  3. Demoníaco (+25 Daño mágico)");
        int op = leerOpcion(1, 3);
        return switch (op) { case 1 -> new FabricaVikingo(); case 2 -> new FabricaElfica(); default -> new FabricaDemoniaca(); };
    }

    private void combatePrueba(Personaje heroe) {
        System.out.println("\n¡COMBATE DE PRUEBA!");
        Goblin goblin = new Goblin();
        System.out.printf("%s ataca a un %s...%n", heroe.getNombre(), goblin.getNombre());
        for (int r = 1; r <= 5 && goblin.getVida() > 0; r++) {
            System.out.printf("[Ronda %d] ", r);
            heroe.atacar(goblin);
        }
        System.out.println(goblin.getVida() <= 0 ? "\n🏆 ¡Victoria!" : "\n⚠ El Goblin sobrevivió...");
    }

    private int leerOpcion(int min, int max) {
        int op = -1;
        while (op < min || op > max) {
            System.out.print("Opción: ");
            try { op = Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Ingresa un número válido."); }
        }
        return op;
    }
}