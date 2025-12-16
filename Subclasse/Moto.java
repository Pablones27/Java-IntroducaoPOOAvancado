package IntroducaoPOOAvancado.Subclasse;

import IntroducaoPOOAvancado.SuperClasse.Veiculo;

public class Moto extends Veiculo {
    private int cilindradas;

    public Moto (String marca, String modelo, int ano, double preco, int cilindradas){
        super(marca, modelo, ano, preco);
        this.cilindradas = cilindradas;
    }

    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Cilindradas: " + cilindradas);
    }
}