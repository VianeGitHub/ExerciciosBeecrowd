package exerciciosbeecrowd;

import java.util.Scanner;

/**
 * Escreva um programa que leia um valor inteiro N (1 < N < 1000). Este N é a quantidade de linhas de saída que serão apresentadas na execução do programa.
 *
 * Entrada
 * O arquivo de entrada contém um número inteiro positivo N.
 *
 * Saída
 * Imprima a saída conforme o exemplo fornecido.
 */
public class b1143 {
    static void main() {
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i = 1; i <= n; i++) {
            int quadrado = i * i;
            int cubo =  i * i * i;
            System.out.println(i + " " +  quadrado + " " + cubo);
        }
        sc.close();
    }
}
