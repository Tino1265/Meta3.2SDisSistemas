interface FabricaPersonajes {
    Personaje crearPersonaje(String nombre);
}

class FabricaGuerrero implements FabricaPersonajes {
    public Personaje crearPersonaje(String nombre) { return new Guerrero(nombre); }
}

class FabricaMago implements FabricaPersonajes {
    public Personaje crearPersonaje(String nombre) { return new Mago(nombre); }
}

class FabricaArquero implements FabricaPersonajes {
    public Personaje crearPersonaje(String nombre) { return new Arquero(nombre); }
}