import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Vamos verificar uma equação de segundo grau." +
                "\n Veremos se ela tem raízes reais e quais são." +
                "\n Lembrando que uma equação de segundo grau é formada conforme o exemplo." +
                "\n EX.: ax² + bx + c = 0 ");

        System.out.println("Conforme exemplo a cima, digite as informações necessarias para calcularmos," +
                           " comece dando valor para \"a\"." +
                "Digite um valor para a:  ");

        double a = scan.nextDouble();

        System.out.println("Agora de um valor para b.");

        double b = scan.nextDouble();

        System.out.println("E por último um valor para c");

        double c = scan.nextDouble();

        double delta = (b*b) - 4*a*c;

        double x1 = (-b + Math.sqrt(delta))/2*a;

        double x2 = (-b - Math.sqrt(delta))/2*a;

        if (a == 0){
            System.out.println("Essa não é uma equação de segundo grau");

        } else if (delta > 0) {

            double primeiraRaiz = x1;
            double segundaRaiz = x2;
            System.out.println(" As raízes reais são:" +
                    "\n X1 = "+primeiraRaiz+" e X2 = "+segundaRaiz);

        } else if (delta == 0) {

            double unicaRaiz = x1;

            System.out.println(" Essa equação tem uma única raíz que é "+ unicaRaiz);

        } else if (delta < 0) {

            System.out.println(" Está equação não tem raises reais. ");

        }


    }
}