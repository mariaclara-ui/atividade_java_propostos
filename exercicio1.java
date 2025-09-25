import java.util.Scanner;
public class exercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Adicione o primeiro número:");
        int numero1= sc.nextInt();
        System.out.println("O primeiro numero sera:" +numero1);
        System.out.println("Adicione o segundo número:");
        int numero2= sc.nextInt();
        System.out.println("O segundo numero sera:" +numero2);
        int soma = numero1+numero2;
        System.out.printf("A soma sera:"+soma);

    }
}
