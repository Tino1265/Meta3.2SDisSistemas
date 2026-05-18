interface FabricaEquipamiento {
    Arma     crearArma();
    Armadura crearArmadura();
    String   getTematica();
    String   getBonusDescripcion();
    void     aplicarBonus(Personaje personaje);
}

class FabricaVikingo implements FabricaEquipamiento {
    public Arma     crearArma()           { return new ArmaVikingo(); }
    public Armadura crearArmadura()       { return new ArmaduraVikingo(); }
    public String   getTematica()         { return "Vikingo"; }
    public String   getBonusDescripcion() { return "+15 Fuerza"; }
    public void aplicarBonus(Personaje p) {
        if (p instanceof Guerrero g) g.addFuerza(15);
    }
}

class FabricaElfica implements FabricaEquipamiento {
    public Arma     crearArma()           { return new ArmaElfica(); }
    public Armadura crearArmadura()       { return new ArmaduraElfica(); }
    public String   getTematica()         { return "Élfico"; }
    public String   getBonusDescripcion() { return "+20 Puntería"; }
    public void aplicarBonus(Personaje p) {
        if (p instanceof Arquero a) a.addPunteria(20);
    }
}

class FabricaDemoniaca implements FabricaEquipamiento {
    public Arma     crearArma()           { return new ArmaDemoniaca(); }
    public Armadura crearArmadura()       { return new ArmaduraDemoniaca(); }
    public String   getTematica()         { return "Demoníaco"; }
    public String   getBonusDescripcion() { return "+25 Daño mágico"; }
    public void aplicarBonus(Personaje p) {
        if (p instanceof Mago m) m.addMana(25);
    }
}