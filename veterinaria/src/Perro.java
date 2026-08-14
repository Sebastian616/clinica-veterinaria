public class Perro extends Animal {
    public String raza;
    public int edad;

    public Perro(String color, int extremidades, int dientes, String raza, int edad) {
        super(color, extremidades, dientes);
        this.raza = raza;
        this.edad = edad;
    }

    public String getRaza() {
        return raza;
    }

    public int getEdad() {
        return edad;
    }

    @Override
    public double valorConsulta(){
        return 45000 + (edad * 3000);

    }
}
