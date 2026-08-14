public class Gato extends Animal{
    public boolean esEsterilizado;

    public Gato(String color, int extremidades, int dientes, boolean esEsterilizado) {
        super(color, extremidades, dientes);
        this.esEsterilizado = esEsterilizado;
    }

    public boolean isEsEsterilizado() {
        return esEsterilizado;
    }

    @Override
    public double valorConsulta() {
        return 38000;
    }
}
