interface Armadura {
    int    getDefensa();
    String getNombre();
    void   proteger(Personaje portador, int daño);
}

class ArmaduraVikingo implements Armadura {
    public int    getDefensa() { return 30; }
    public String getNombre()  { return "Armadura de cuero y metal"; }
    public void proteger(Personaje portador, int daño) {
        System.out.printf("  🛡 Armadura vikinga absorbe %d de daño!%n", Math.min(daño, 30));
    }
}

class ArmaduraElfica implements Armadura {
    public int    getDefensa() { return 22; }
    public String getNombre()  { return "Túnica de hojas de árbol"; }
    public void proteger(Personaje portador, int daño) {
        System.out.printf("  🍃 Túnica élfica absorbe %d de daño!%n", Math.min(daño, 22));
    }
}

class ArmaduraDemoniaca implements Armadura {
    public int    getDefensa() { return 40; }
    public String getNombre()  { return "Armadura de escamas de dragón"; }
    public void proteger(Personaje portador, int daño) {
        System.out.printf("  🐉 Armadura demoníaca absorbe %d de daño!%n", Math.min(daño, 40));
    }
}