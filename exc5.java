package excecao;

import java.util.Scanner;

public class exc5 {

	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);

		double v1 = 0, v2 = 0, v3 = 0;

		try {
			System.out.println("informe o valor 1: ");
			v1 = ler.nextDouble();
			System.out.println("informe o valor 2: ");
			v2 = ler.nextDouble();
			System.out.println("informe o valor 3: ");
			v3 = ler.nextDouble();

			if (v1 == v2 && v1 == v3)
				System.out.println("todos iguais");
			else if (v1 > v2 && v1 > v3)
				System.out.println(" o valor 1 é maior " + v1);
			else if (v2 > v3)
				System.out.println("o valor 2 é o maior " + v2);
			else
				System.out.println("o valor 3 é o maior " + v3);
		} catch (Exception e) {
			System.out.println("digite um numero valido: ");
		}
		ler.close();
	}

}
