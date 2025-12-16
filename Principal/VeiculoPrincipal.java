package IntroducaoPOOAvancado.Principal;
import java.util.ArrayList;
import java.util.Scanner;

import IntroducaoPOOAvancado.Subclasse.Carro;
import IntroducaoPOOAvancado.Subclasse.Moto;
import IntroducaoPOOAvancado.SuperClasse.Veiculo;

public class VeiculoPrincipal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList <Veiculo> lista = new ArrayList<>();

        int escolha = 0;

        while (escolha != 10) {
            
            System.out.println("---------- Menu ----------");
            System.out.println("[1] Cadastrar um Carro");
            System.out.println("[2] Cadastrar uma Moto");
            System.out.println("[3] Listar todos os carros");
            System.out.println("[4] Listar todas as motos");
            System.out.println("[5] Listar todos os veículos");
            System.out.println("[6] Alterar preço de um carro");
            System.out.println("[7] Alterar preço de uma moto");
            System.out.println("[8] Procurar um carro");
            System.out.println("[9] Procurar uma moto");
            System.out.println("[10] Sair");
            escolha = sc.nextInt();
            sc.nextLine();

            switch (escolha) {
                case 1:{
                    System.out.println("Digite a marca do carro: ");
                    String marca = sc.nextLine();

                    System.out.println("Digite o modelo do carro: ");
                    String modelo = sc.nextLine();

                    System.out.println("Digite o ano do carro: ");
                    int ano = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Digite o preço do carro: ");
                    double preco = sc.nextDouble();
                    sc.nextLine();

                    System.out.println("Digite quantas portas tem o carro: ");
                    int portas = sc.nextInt();
                    sc.nextLine();

                    Carro carro = new Carro(marca, modelo, ano, preco, portas);
                    lista.add(carro);

                    System.out.println("Carro cadastrado com sucesso!");
                    
                    break;
                }

                case 2:{
                    System.out.println("Digite a marca da moto: ");
                    String marca = sc.nextLine();
                    
                    System.out.println("Digite o modelo da moto: ");
                    String modelo = sc.nextLine();

                    System.out.println("Digite o ano da moto: ");
                    int ano = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Digite o preço da moto: ");
                    double preco = sc.nextDouble();
                    sc.nextLine();

                    System.out.println("Digite as cilindradas da moto: ");
                    int cilindradas = sc.nextInt();
                    sc.nextLine();

                    Moto moto = new Moto(marca, modelo, ano, preco, cilindradas);
                    lista.add(moto);

                    System.out.println("Moto cadastrada com sucesso!");

                    break;
                }

                case 3:{
                    boolean encontrouCarro = false;

                    for (Veiculo v : lista){
                        if (v instanceof Carro) {
                            v.mostrarInfo();
                            System.out.println("----------");
                            encontrouCarro = true;
                        }
                    }

                    if (!encontrouCarro) {
                        System.out.println("Nenhum carro cadastrado!");
                    }

                    break;
                }

                case 4:{
                    boolean encontrouMoto = false;

                    for (Veiculo v : lista){
                        if (v instanceof Moto) {
                            v.mostrarInfo();
                            System.out.println("----------");
                            encontrouMoto = true;
                        }
                    }

                    if (!encontrouMoto) {
                        System.out.println("Nenhuma moto cadastrada!");
                    }

                    break;
                }

                case 5:{
                    boolean encontrouCarro = false;

                    for (Veiculo v : lista){
                        if (v instanceof Carro) {
                            v.mostrarInfo();
                            System.out.println("-------------");
                            encontrouCarro = true;
                        }
                    }

                    if (!encontrouCarro) {
                        System.out.println("Nenhum carro cadastrado!");
                    }

                    boolean encontrouMoto = false;

                    for (Veiculo l : lista){
                        if (l instanceof Moto) {
                            l.mostrarInfo();
                            System.out.println("------------");
                            encontrouMoto = true;
                        }
                    }

                    if (!encontrouMoto) {
                        System.out.println("Nenhuma moto cadastrada!");
                    }

                    break;
                }

                case 6:{
                    System.out.println("Digite o carro que deseja encontrar: ");
                    String buscaCarro = sc.nextLine();

                    boolean encontrarCarro = false;

                    for (Veiculo v : lista){
                        if (v instanceof Carro){
                            Carro c = (Carro) v;

                            if (c.getModelo().equalsIgnoreCase(buscaCarro)) {
                                System.out.println("Carro encontrado!");
                                System.out.println("-------------------");
                                c.mostrarInfo();

                                System.out.println("Digite o preço atualizado: ");
                                double novoPreco = sc.nextDouble();
                                sc.nextLine();

                                c.setPreco(novoPreco);

                                System.out.println("Preço atualizado com sucesso!");

                                encontrarCarro = true;

                                break;
                            }
                        } 
                    }

                    if (!encontrarCarro) {
                        System.out.println("Carro não encontrado!");
                    }

                    break;
                }

                case 7:{
                    System.out.println("Digite a moto que deseja procurar: ");
                    String buscaMoto = sc.nextLine();

                    boolean encontrarMoto = false;

                    for (Veiculo v : lista){
                        if (v instanceof Moto) {
                            Moto m = (Moto) v;

                            if (m.getModelo().equalsIgnoreCase(buscaMoto)) {
                                System.out.println("Moto encontrada!");
                                System.out.println("-------------------");
                                m.mostrarInfo();

                                System.out.println("Digite o preço atualizado: ");
                                double novoPreco = sc.nextDouble();
                                sc.nextLine();

                                m.setPreco(novoPreco);

                                System.out.println("Preço atualizado com sucesso!");

                                encontrarMoto = true;

                                break;
                            }
                        }
                    }

                    if (!encontrarMoto) {
                        System.out.println("Moto não encontrada!");
                    }

                    break;
                }

                case 8:{
                    System.out.println("Digite o carro que deseja encontrar: ");
                    String buscarCarro = sc.nextLine();

                    boolean encontrarCarro = false;

                    for (Veiculo v : lista){
                        if (v instanceof Carro){
                            Carro c = (Carro) v;

                            if(c.getModelo().equalsIgnoreCase(buscarCarro)){
                                System.out.println("Carro encontrado!");
                                System.out.println("--------------");

                                c.mostrarInfo();

                                encontrarCarro = true;

                                break;
                            }
                        }
                    }

                    if (!encontrarCarro) {
                        System.out.println("Carro não encontrado!");
                    }

                    break;
                }

                case 9:{
                    System.out.println("Digite a moto que deseja procurar: ");
                    String buscaMoto = sc.nextLine();

                    boolean encontrarMoto = false;

                    for(Veiculo v : lista){
                        if (v instanceof Moto){
                            Moto m = (Moto) v;

                            if (m.getModelo().equalsIgnoreCase(buscaMoto)){
                                System.out.println("Moto encontrada!");
                                System.out.println("-----------------");
                                m.mostrarInfo();

                                encontrarMoto = true;

                                break;
                            }
                        }
                    }

                    if (!encontrarMoto) {
                        System.out.println("Moto não encontrada!");
                    }

                    break;
                }

                case 10:
                    System.out.println("Encerrando....");
                    escolha = 10;

                    break;

                default:
                    System.out.println("Número inválido!");

                    break;
            }
        }

        sc.close();
    }
}