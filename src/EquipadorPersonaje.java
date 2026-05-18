public class EquipadorPersonaje {
    public void equipar(Personaje personaje, FabricaEquipamiento fabrica) {
        PersonajeBase pb = (PersonajeBase) personaje;

        Arma     arma     = fabrica.crearArma();
        Armadura armadura = fabrica.crearArmadura();

        System.out.println("\n--- EQUIPAMIENTO OBTENIDO (" + fabrica.getTematica() + ") ---");
        System.out.printf("  ☠ Arma    : %s (Daño: %d)%n",     arma.getNombre(),     arma.getDaño());
        System.out.printf("  🛡 Armadura: %s (Defensa: %d)%n", armadura.getNombre(), armadura.getDefensa());

        pb.equiparArma(arma);
        pb.equiparArmadura(armadura);
        fabrica.aplicarBonus(personaje);

        System.out.println("\n--- " + pb.getNombre().toUpperCase() + " EQUIPADO ---");
        pb.mostrarInfo();
    }
}