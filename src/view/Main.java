package view;

import java.io.FileNotFoundException;
import java.io.IOException;

import controller.FifaController;
import model.Player;
import model.lists.List;
import model.lists.Pilha;

public class Main {
	public static void main(String[] args) {
		FifaController controller = new FifaController();
		String filePath = System.getProperty("user.home") + "/temp";
		String fileName = "FifaData.csv";

		try {
			Pilha<Player> pilha = controller.empilhaBrasileiros(filePath, fileName);
			System.err.println("Pilha criada!\n\r");

			controller.desmpilhaBonsBrasileiros(pilha);
			System.err.println("Pilha lida!\r\n");

			List<Player> lista = controller.listaRevelacoes(filePath, fileName);
			System.err.println("Lista criada!\r\n");

			controller.buscaListaBonsJovens(lista);
			System.err.println("Lista lida!\r\n");

		} catch (FileNotFoundException e) {
			System.err.println(e.getMessage());
		} catch (IOException e) {
			System.err.println(e.getMessage());
		}
	}
}
