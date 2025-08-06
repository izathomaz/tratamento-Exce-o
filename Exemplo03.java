package tratamento_excecao;

import java.util.ArrayList;

public class Exemplo03 {

	public static void main(String[] args) {

		ArrayList<String> nomes = new ArrayList<>();

		
		nomes.add("Alice");
		nomes.add("Bob);");
		nomes.add("Charlie");
		
		try {
		System.out.println("Nome: " + nomes.get(5));
		} catch (Exception erro) {
		System.out.println("O indice da arrayList é inferior ao pedido!");
		}

	}

}
