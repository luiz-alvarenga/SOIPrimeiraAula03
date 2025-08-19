package view;
import controller.OperacoesController;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        OperacoesController op= new OperacoesController();
        Scanner scan = new Scanner(System.in);

        System.out.println("Digite a quantidade de números a serem digitados: ");
        int quantidade;
        do { // faz a coleta da quantiade de elementos do vetor, limitando a entrada a 100
            quantidade = scan.nextInt();
            if (quantidade < 0 || quantidade > 100) {
                System.out.println("Valor inválido! A quantidade deve ser um número inteiro positivo até 100.");
            }
        } while (quantidade > 100 && quantidade < 1);

        int[] vetor = new int[quantidade];

        for (int i = 0; i < quantidade; i++) { // faz a coleta dos valores que serão atribuídos ao vetor
            System.out.println("Digite o " + (i + 1) + "o valor: ");
            vetor[i] = scan.nextInt();
        }

        op.verParOuImpar(vetor);
        
        scan.close();
    }
}
