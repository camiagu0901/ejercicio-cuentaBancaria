public class Personaje {
    private String nombre;
    private Integer puntosVida;
    private Integer defensa;
    private Integer ataque;

    public Personaje(String nombre, Integer puntosVida, Integer defensa, Integer ataque){
    this.nombre = nombre;
    this.puntosVida = puntosVida;
    this.defensa = defensa;
    this.ataque = ataque;
    }

    public void mostrarPersonaje(){
        System.out.println("nombre del personaje" + nombre);
        System.out.println("puntos de vida del personaje" + puntosVida);
        System.out.println("defensa del personaje" + defensa);
        System.out.println("ataque del personaje" + ataque);
    }

    public static void main(String[]args){
        Personaje goku = new Personaje("goku",100,80,300);
        Personaje vegetta = new Personaje("vegetta",100,80,300);

        goku.mostrarPersonaje();
        vegetta.mostrarPersonaje();
    }
}

