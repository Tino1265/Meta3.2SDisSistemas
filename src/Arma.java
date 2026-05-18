interface Arma {
    int    getDaño();
    String getNombre();
    void   usar(Personaje portador, Personaje objetivo);
}

class ArmaVikingo implements Arma {
    public int    getDaño()   { return 45; }
    public String getNombre() { return "Hacha de dos manos"; }
    public void usar(Personaje portador, Personaje objetivo) {
        System.out.printf("  🪓 %s usa el Hacha de dos manos contra %s!%n", portador.getNombre(), objetivo.getNombre());
        objetivo.recibirDaño(45);
    }
}

class ArmaElfica implements Arma {
    public int    getDaño()   { return 38; }
    public String getNombre() { return "Arco largo élfico"; }
    public void usar(Personaje portador, Personaje objetivo) {
        System.out.printf("  🏹 %s dispara el Arco largo élfico contra %s!%n", portador.getNombre(), objetivo.getNombre());
        objetivo.recibirDaño(38);
    }
}

class ArmaDemoniaca implements Arma {
    public int    getDaño()   { return 55; }
    public String getNombre() { return "Espada de fuego infernal"; }
    public void usar(Personaje portador, Personaje objetivo) {
        System.out.printf("  🔥 %s desata la Espada de fuego infernal sobre %s!%n", portador.getNombre(), objetivo.getNombre());
        objetivo.recibirDaño(55);
    }
}