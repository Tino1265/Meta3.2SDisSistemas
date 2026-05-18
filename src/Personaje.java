interface Personaje {
    String getNombre();
    int getNivel();
    int getVida();
    void recibirDaño(int daño);
    void atacar(Personaje objetivo);
    void subirNivel();
    String getClasePersonaje();
    void mostrarInfo();
}

abstract class PersonajeBase implements Personaje {
    protected String nombre;
    protected int nivel, vida, vidaMax;
    protected Arma arma;
    protected Armadura armadura;

    public PersonajeBase(String nombre) {
        this.nombre = nombre;
        this.nivel = 1;
        this.vida = 100;
        this.vidaMax = 100;
    }

    public String getNombre()  { return nombre; }
    public int    getNivel()   { return nivel; }
    public int    getVida()    { return vida; }

    public void recibirDaño(int daño) {
        int dañoReal = armadura != null ? Math.max(0, daño - armadura.getDefensa()) : daño;
        vida = Math.max(0, vida - dañoReal);
    }

    public void atacar(Personaje objetivo) {
        int daño = calcularDaño();
        System.out.printf("  ⚔ %s ataca a %s por %d de daño!%n", nombre, objetivo.getNombre(), daño);
        objetivo.recibirDaño(daño);
        if (objetivo.getVida() <= 0)
            System.out.printf("  %s ha sido derrotado!%n", objetivo.getNombre());
    }

    public void subirNivel() {
        nivel++;
        vidaMax += 20;
        vida = vidaMax;
        System.out.printf("  ⬆ %s sube al nivel %d! Vida máxima: %d%n", nombre, nivel, vidaMax);
    }

    public void equiparArma(Arma a)      { this.arma = a; }
    public void equiparArmadura(Armadura a) { this.armadura = a; }
    public Arma     getArma()     { return arma; }
    public Armadura getArmadura() { return armadura; }

    protected abstract int calcularDaño();
}

class Guerrero extends PersonajeBase {
    private int fuerza;

    public Guerrero(String nombre) {
        super(nombre);
        this.fuerza = 15 + (int)(Math.random() * 6);
    }

    public int  getFuerza()           { return fuerza; }
    public void addFuerza(int bonus)  { fuerza += bonus; }
    public String getClasePersonaje() { return "Guerrero"; }
    protected int calcularDaño()      { return (arma != null ? arma.getDaño() : 10) + fuerza; }

    public void mostrarInfo() {
        System.out.printf("  %s el Guerrero - Nivel %d | Vida: %d | Fuerza: %d%n", nombre, nivel, vida, fuerza);
        if (arma     != null) System.out.printf("    ⚔ Arma    : %s (Daño: %d)%n", arma.getNombre(), arma.getDaño());
        if (armadura != null) System.out.printf("    🛡 Armadura: %s (Defensa: %d)%n", armadura.getNombre(), armadura.getDefensa());
    }
}

class Mago extends PersonajeBase {
    private int mana;

    public Mago(String nombre) {
        super(nombre);
        this.mana = 50 + (int)(Math.random() * 51);
    }

    public int  getMana()           { return mana; }
    public void addMana(int bonus)  { mana += bonus; }
    public String getClasePersonaje() { return "Mago"; }
    protected int calcularDaño()      { return (arma != null ? arma.getDaño() : 8) + mana / 4; }

    public void mostrarInfo() {
        System.out.printf("  %s el Mago - Nivel %d | Vida: %d | Mana: %d%n", nombre, nivel, vida, mana);
        if (arma     != null) System.out.printf("    ⚔ Arma    : %s (Daño: %d)%n", arma.getNombre(), arma.getDaño());
        if (armadura != null) System.out.printf("    🛡 Armadura: %s (Defensa: %d)%n", armadura.getNombre(), armadura.getDefensa());
    }
}

class Arquero extends PersonajeBase {
    private int punteria;

    public Arquero(String nombre) {
        super(nombre);
        this.punteria = 70 + (int)(Math.random() * 21);
    }

    public int  getPunteria()           { return punteria; }
    public void addPunteria(int bonus)  { punteria += bonus; }
    public String getClasePersonaje()   { return "Arquero"; }
    protected int calcularDaño()        { return (arma != null ? arma.getDaño() : 12) + punteria / 5; }

    public void mostrarInfo() {
        System.out.printf("  %s el Arquero - Nivel %d | Vida: %d | Puntería: %d%n", nombre, nivel, vida, punteria);
        if (arma     != null) System.out.printf("    ⚔ Arma    : %s (Daño: %d)%n", arma.getNombre(), arma.getDaño());
        if (armadura != null) System.out.printf("    🛡 Armadura: %s (Defensa: %d)%n", armadura.getNombre(), armadura.getDefensa());
    }
}

class Goblin extends PersonajeBase {
    public Goblin() { super("Goblin"); this.vida = 60; this.vidaMax = 60; }
    public String getClasePersonaje() { return "Enemigo"; }
    protected int calcularDaño()      { return 10; }
    public void mostrarInfo()         { System.out.printf("  Goblin - Vida: %d%n", vida); }
}