public abstract class Animal {
    public int dientes;
    public String color;
    public int extremidades;

    public Animal(String color, int extremidades, int dientes) {
        this.color = color;
        this.extremidades = extremidades;
        this.dientes = dientes;
    }

    public String getColor() {
        return color;
    }

    public int getExtremidades() {
        return extremidades;
    }

    public int getDientes() {
        return dientes;
    }

    public abstract double valorConsulta();
    public void ficha(){
        String fichaAnimal = "el animal tiene " + dientes + " dientes" +
                "\n es de color " + color +
                "\n tiene " + extremidades + "extremidades" +
                "\n el valor de consulta es " + valorConsulta();

        System.out.println(fichaAnimal);
    }

}
