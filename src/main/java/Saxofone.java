package escolademusica;


public class Saxofone extends InstrumentoMusical {
    private String tipo;
    
public Saxofone(String nome, String material, String tipo){
    super(nome, material);
    this.tipo = tipo;
}

@Override
public void tocar(){
    System.out.println("Tocando jazz suave no " + super.getNome() + " " + tipo + "...");
    System.out.println("Melodia envolvente de saxofone ");
}

@Override
public void afinar(){    
    super.afinar();
    System.out.println("ajustando á enmbocadura e as c haves do saxofone.");
}