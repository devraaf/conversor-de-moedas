package devraaf.conversor.moedas.model;

import devraaf.conversor.moedas.service.ConversorDeMoedas;

import java.io.IOException;
import java.util.Scanner;

public class MainMenu {
    public void exibeMenu(){

        Scanner leitura = new Scanner(System.in);
        ConversorDeMoedas conversor = new ConversorDeMoedas();

        int opcao = -1;

        while (true) {

            System.out.println("\n=== CONVERSOR DE MOEDAS ===");
            System.out.println("1 - Dólar (USD) → Real (BRL)");
            System.out.println("2 - Real (BRL) → Dólar (USD)");
            System.out.println("3 - Euro (EUR) → Real (BRL)");
            System.out.println("4 - Real (BRL) → Euro (EUR)");
            System.out.println("5 - Real (BRL) → Peso argentino (ARS)");
            System.out.println("6 - Real (BRL) → Peso chileno (CLP)");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = leitura.nextInt();

            if (opcao == 0) {
                System.out.println("Encerrando o programa. Até logo!");
                break;
            }

            System.out.print("Digite o valor para conversão: ");
            double valor = leitura.nextDouble();

            String moedaBase = "";
            String moedaDestino = "";

            switch (opcao) {
                case 1 -> {
                    moedaBase = "USD";
                    moedaDestino = "BRL";
                }
                case 2 -> {
                    moedaBase = "BRL";
                    moedaDestino = "USD";
                }
                case 3 -> {
                    moedaBase = "EUR";
                    moedaDestino = "BRL";
                }
                case 4 -> {
                    moedaBase = "BRL";
                    moedaDestino = "EUR";
                }
                case 5 -> {
                    moedaBase = "BRL";
                    moedaDestino = "ARS";
                }
                case 6 -> {
                    moedaBase = "BRL";
                    moedaDestino = "CLP";
                }
                default -> {
                    System.out.println("Opção inválida.");
                    continue;
                }
            }

            FiltroMoedas dados;

            try {
                dados = conversor.buscaCotacao(moedaBase);
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            if (dados.getConversionRates() == null) {
                System.out.println("Erro ao obter taxas de câmbio.");
                continue;
            }

            double taxa = dados.getConversionRates().get(moedaDestino);
            double resultado = valor * taxa;

            System.out.printf(
                    "Resultado: %.2f %s = %.2f %s%n",
                    valor, moedaBase, resultado, moedaDestino
            );
        }
        leitura.close();
    }
}

