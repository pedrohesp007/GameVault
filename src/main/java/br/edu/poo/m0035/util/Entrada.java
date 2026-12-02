package br.edu.poo.m0035.util;

import java.util.Scanner;

public class Entrada {

    private static final Scanner scanner = new Scanner(System.in);

    public static String lerTexto(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = scanner.nextLine().trim();

            if (!texto.isEmpty()) {
                return texto;
            }

            System.out.println("O campo nao pode ficar vazio!");
        }
    }

    public static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);

            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero inteiro valido!");
            }
        }
    }

    public static double lerDouble(String mensagem,
                                   double minimo, double maximo) {
        while (true) {
            System.out.print(mensagem);

            try {
                double valor = Double.parseDouble(
                        scanner.nextLine().trim().replace(",", ".")
                );

                if (Double.isFinite(valor)
                        && valor >= minimo && valor <= maximo) {
                    return valor;
                }

                System.out.println("Valor fora do intervalo permitido!");

            } catch (NumberFormatException e) {
                System.out.println("Digite um numero valido!");
            }
        }
    }
}