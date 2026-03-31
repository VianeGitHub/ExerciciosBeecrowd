package exerciciosbeecrowd;

import java.util.Scanner;

/**
 * Escreva um programa que leia dois valores X e Y. A seguir, mostre uma sequência de 1 até Y, passando para a próxima linha a cada X números.
 *
 * Entrada
 * O arquivo de entrada contém dois valores inteiros, (1 < X < 20) e (X < Y < 100000).
 *
 * Saída
 * Cada sequência deve ser impressa em uma linha apenas, com 1 espaço em branco entre cada número, conforme exemplo abaixo.
 * Não deve haver espaço em branco após o último valor da linha.
 */
public class b1145 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int y = sc.nextInt();

        for (int i = 1; i <= y; i++) {

            // Verifica se é o último número da linha
            if (i % x == 0) {
                System.out.println(i); // imprime e quebra linha
            } else {
                System.out.print(i + " "); // imprime com espaço
            }
        }
        sc.close();
    }
}
