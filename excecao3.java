package excecao;

import java.util.ArrayList;

public class excecao3 {

	public static void main(String[] args) {
		ArrayList<String> nomes = new ArrayList<>();

		nomes.add("Alice");
		nomes.add("Bob");
		nomes.add("Charlie");
		try {
			System.out.println("nome: " + nomes.get(5));
		} catch (Exception e) {
			System.out.println("ArrayList é menor que 5 ");
		}

	}
}
