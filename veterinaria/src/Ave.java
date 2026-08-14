public class Ave extends Animal{
    public double pesoGramos;

    public Ave(String color, int extremidades, int dientes, double pesoGramos) {
        super(color, extremidades, dientes);
        this.pesoGramos = pesoGramos;
    }

    public double getPesoGramos() {
        return pesoGramos;
    }

    @Override
    public double valorConsulta(){
        return 28000 + (100 * pesoGramos);
    }
}
