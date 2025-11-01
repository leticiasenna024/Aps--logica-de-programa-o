
import java.util.Scanner;

public class Calculadora {

    public static void main(String[] args) {
        int resultado = 0;
        int numero1, numero2;
        System.out.println("menu: 1 subtração, 2 adição e 3 sair");
        Scanner ler = new Scanner(System.in);
        int opcao = ler.nextInt();
        if (opcao == 3) {
            System.out.println("Tchau");
        } else {
            System.out.println("Digite número 1");
            numero1 = ler.nextInt();
            System.out.println("Digite número 2");
            numero2 = ler.nextInt();

            switch (opcao) {

                case 1:
                    resultado = numero1 - numero2;
                    System.out.println("Resultado é " + resultado);
                    break;
                case 2:
                    resultado = numero1 + numero2;
                    System.out.println("Resultado é " + resultado);
                    break;

            }
            String controle = "é primo";
            for (int contador = 2; contador < resultado; contador++) {
                

                if (resultado % contador == 0) {
                    
                    controle = "não é primo";

                }
            }
            System.out.println("Resultado final de " + resultado + " " + controle);

        }

    }

}
