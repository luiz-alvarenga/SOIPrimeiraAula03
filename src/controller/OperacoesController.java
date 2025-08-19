package controller;

public class OperacoesController {

    public OperacoesController() {
        super();
    }

    public void verParOuImpar(int[] vetor) {

        for (int verificar : vetor) { // verifica posição a posição, se o número é ímpar ou par e múltiplo de 10
            if (verificar % 2 != 0) {
                System.out.println(verificar+ " É um número ímpar.");
            } else if (verificar % 10 == 0) {
                System.out.println(verificar+ " É um número par e múltiplo de 10.");
            }
        }
    }
}
