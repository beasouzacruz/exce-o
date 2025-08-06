package excecao;

import java.util.Scanner;

public class exceçao2 {

	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);
		int a, b;
        try {
		System.out.println("informe o primeiro valor: ");
		a = ler.nextInt();

		System.out.println("informe o segundo valor: ");
		b = ler.nextInt();
	    } catch (Exception e) {
		System.out.println(" informe um valor do tipo inteiro");
		System.exit(0);
	    }
		System.out.println("resultados");
		System.out.println("soma: " + (a + b));
		System.out.println("subtracao: " + (a - b));
		System.out.println("multiplicacao: " + (a * b));
		try {
			System.out.println("divisao inteira: " + (a % b));
			System.out.println("divisao exata: " + ((double) a / b));
		} catch (Exception e) {
			System.out.println("não existe divisao por 0");
		}
	    
	}

}
