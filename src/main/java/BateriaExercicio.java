package escolademusica;

public class BateriaExercicio {

public class BateriaExercicio extends InstrumentoMusical {
    private int numeroPecas;

    public BateriaExercicio(String nome, String material, int numeroPecas) {
        super(nome, material);
        this.numeroPecas = numeroPecas;
    }

    @Override
    public void tocar() {
        System.out.println("Marcando o ritmo na " + nome + " com " + this.getNumeroPecas() + " peças!");
        System.out.println("Boom! Tss! Boom! Tss!");
    }

    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Ajustando a tensão das peles dos tambores.");
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
    }

    public int getNumeroPecas() {
        return numeroPecas;
    }

    public void setNumeroPecas(int numeroPecas) {
        this.numeroPecas = numeroPecas;
    }
}
 
}