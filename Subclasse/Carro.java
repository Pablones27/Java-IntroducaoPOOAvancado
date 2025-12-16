package IntroducaoPOOAvancado.Subclasse;

import IntroducaoPOOAvancado.SuperClasse.Veiculo;

public class Carro extends Veiculo {
    private int portas;

    public Carro (String marca, String modelo, int ano, double preco, int portas){
        super(marca, modelo, ano, preco);
        this.portas = portas;
    }

    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Quantidade de portas: " + portas);
    }
}