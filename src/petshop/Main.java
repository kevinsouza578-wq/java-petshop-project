package br.com.kevin.petshop;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Pet> listaPet = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        boolean controle = true;

        System.out.println("============================");
        System.out.println("Seja bem-vindo ao petshop do povo");
        System.out.println("=============================");

        do {
            System.out.println();
            System.out.println("Escolha uma das opções");
            System.out.println("1 - adicionar novo pet");
            System.out.println("2 - mostrar pets cadastrados");
            System.out.println("3 - contratar serviço");
            System.out.println("4 - finalizar programa");

            int escolha = sc.nextInt();

            switch (escolha) {
                case 1:
                    Pet pet = new Pet();

                    System.out.print("Digite o nome do pet: ");
                    pet.nome = sc.next();

                    System.out.print("Digite a idade do pet: ");
                    pet.idade = sc.nextInt();

                    System.out.println("Digute o tipo de pet: ");
                    pet.tipo = sc.next();

                    System.out.print("Digite a raça do pet: ");
                    pet.raca = sc.next();

                    System.out.print("Digite o peso do pet: ");
                    pet.peso = sc.nextDouble();

                    listaPet.add(pet);
                    System.out.println("Pet cadastrado com sucesso!");
                    break;

                case 2:
                    if (listaPet.isEmpty()) {
                        System.out.println("Nenhum pet encontrado. ");
                    } else {
                        for (Pet p : listaPet) {
                            System.out.println();
                            System.out.println("================================");
                            System.out.println("Nome: " + p.nome);
                            System.out.println("Idade: " + p.idade);
                            System.out.println("Tipo: " + p.tipo);
                            System.out.println("Raça: " + p.raca);
                            System.out.println("Peso: " + p.peso);
                            System.out.println("=================================");

                        }
                    }
                    break;

                case 3:
                    for (int i = 0; i < listaPet.size(); i++){
                    System.out.println((i + 1) + "-" + listaPet.get(i).nome);
                }

                    int numeroPet = sc.nextInt();
                    Pet petEscolhido = listaPet.get(numeroPet - 1);

                System.out.println("Escolha o serviço:");
                System.out.println("1 - Buscar em casa");
                System.out.println("2 - Banho");
                System.out.println("3 - Tosa");
                System.out.println("4 - Banho e Tosa");
                System.out.println("5 - Cortar unha");
                System.out.println("6 - Completo");

                int servico = sc.nextInt();
                double valorServico = 0;

                switch (servico){
                    case 1:
                        valorServico = servicoPet.BUSCAR_EM_CASA;
                        break;
                    case 2:
                        valorServico = servicoPet.BANHO;
                        break;
                    case 3:
                        valorServico = servicoPet.TOSA;
                        break;
                    case 4:
                        valorServico = servicoPet.BANHO_E_TOSA;
                        break;
                    case 5:
                        valorServico = servicoPet.CORTAR_UNHA;
                        break;
                    case 6:
                        valorServico = servicoPet.COMPLETO;
                        break;
                    default:
                        System.out.println("Serviço invalido.");
                        break;

                }

                if (valorServico > 0) {
                    System.out.println("Pet escolhido: " + petEscolhido.nome);
                    System.out.println("Tipo de pet? " + petEscolhido.tipo);
                    System.out.println("Valor do serviço: R$ " + valorServico);
                }
                break;


                case 4:
                    controle = false;
                    System.out.println("Programa encerrado. ");
                    break;

                default:
                    System.out.println("Opção invalida. ");
                    break;
            }
        } while (controle);

        sc.close();
    }
}