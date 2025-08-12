public class    Carro {
    private String color;
    private String marca;
    private String placa;
    private Integer modelo;

    public Carro(String color, String marca, String placa, Integer modelo){
    this.color = color;
    this.marca = marca;
    this.placa = placa;
    this.modelo = modelo;
    }

    public void mostrarCarro(){
        System.out.println("color del carro " + color);
        System.out.println("marca del carro" + marca);
        System.out.println("placa del carro" + placa);
        System.out.println("modelo del carro" + modelo);
    }

    public static void main(String[]args){
        Carro Carro1 = new Carro("negro","toyota","mrx828",2022);
        Carro Carro2 = new Carro("rojo","toyota","xtm243",2023);

        Carro1.mostrarCarro();
        Carro2.mostrarCarro();
    }
}

