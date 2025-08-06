package excecao;

import java.util.Scanner;

public class exceçao1 {

	public static void main(String[] args) {

		int a, b, c;
		Scanner ler = new Scanner(System.in);
		a = 10;
		System.out.println("digite um numero: ");
		b = ler.nextInt();
		try {
			c = a / b;
			System.out.println("valor de c: " + c);
		} catch (Exception erro) {
			System.out.println("não existe divisão por zero");
		}
	}

}
