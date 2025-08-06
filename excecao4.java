package excecao;

import java.util.Scanner;

public class excecao4 {

	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);
		double x;

		try {
			System.out.print("digite uma nota: ");
			x = ler.nextDouble();

			if (x >= 6)
				System.out.println("voce esta aprovado");

			else if (x < 6 && x >= 4)
				System.out.println("exame");

			else
				System.out.println("reprovado");
		} catch (Exception e) {
			System.out.println("digite um numero valido: ");
		}
		ler.close();

	}
}
