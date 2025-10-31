package controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;

import model.Player;
import model.lists.List;
import model.lists.Pilha;
import model.nodes.Node;

public class FifaController implements IFifaController {

	public FifaController() {
		super();
	}

	@Override
	public Pilha<Player> empilhaBrasileiros(String caminho, String nome) throws FileNotFoundException, IOException {

		File directory = new File(caminho);
		if (!directory.exists())
			throw new FileNotFoundException("Path " + caminho + " Not Found.");

		File file = new File(directory, nome);
		if (!file.exists())
			throw new FileNotFoundException("File " + nome + " not Found.");

		try {

			Pilha<Player> stack = new Pilha<Player>();
			FileInputStream fileInputStream = new FileInputStream(file);
			InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream);
			BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
			bufferedReader.readLine();
			String line = bufferedReader.readLine();

			while (line != null) {
				String[] content = line.split(",");
				if (content[5].contains("Brazil")) {
					Player player = new Player();
					player.setName(content[2]);
					player.setAge(Integer.parseInt(content[3]));
					player.setOverall(Integer.parseInt(content[7]));
					stack.push(player);
				}
				line = bufferedReader.readLine();
			}

			fileInputStream.close();
			inputStreamReader.close();
			bufferedReader.close();
			return stack;
		} catch (FileNotFoundException e) {
			throw e;
		} catch (IOException e) {
			throw e;
		}
	}

	@Override
	public void desmpilhaBonsBrasileiros(Pilha<Player> stack) throws IOException {
		if (stack.getSize() <= 0)
			throw new IOException("The list is empty");

		Pilha<Player> newStack = new Pilha<Player>();
		int namesMaxSize = 0;
		while (stack.getFirst() != null) {
			Player player = stack.pull();
			if (player.getOverall() > 80) {
				newStack.push(player);
				if (player.getName().length() > namesMaxSize)
					namesMaxSize = player.getName().length();
			}
		}

		while (newStack.getFirst() != null) {
			Player player = newStack.pull();
			stack.push(player);
		}

		printPlayers(stack, namesMaxSize);
	}

	private void printPlayers(Pilha<Player> stack, int namesMaxSize) {
		StringBuffer text = new StringBuffer();
		while (stack.getSize() != 0) {
			Player player = stack.pull();
			text.append("Name: ").append(player.getName());
			for (int i = player.getName().length(); i < namesMaxSize; i++)
				text.append(" ");

			text.append(" | Overall: ").append(String.format("%3d", player.getOverall()));
			text.append("\r\n");
		}
		System.out.println(text);
	}

	@Override
	public List<Player> listaRevelacoes(String caminho, String nome) throws FileNotFoundException, IOException {

		File directory = new File(caminho);
		if (!directory.exists())
			throw new FileNotFoundException("Path " + caminho + " Not Found.");

		File file = new File(directory, nome);
		if (!file.exists())
			throw new FileNotFoundException("File " + nome + " not Found.");

		try {

			List<Player> list = new List<Player>();
			FileInputStream fileInputStream = new FileInputStream(file);
			InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream);
			BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
			bufferedReader.readLine();
			String line = bufferedReader.readLine();

			while (line != null) {
				String[] content = line.split(",");
				if (Integer.parseInt(content[3]) <= 20) {
					Player player = new Player();
					player.setName(content[2]);
					player.setAge(Integer.parseInt(content[3]));
					player.setOverall(Integer.parseInt(content[7]));
					list.addFirst(player);
				}
				line = bufferedReader.readLine();
			}

			fileInputStream.close();
			inputStreamReader.close();
			bufferedReader.close();
			return list;
		} catch (FileNotFoundException e) {
			throw e;
		} catch (IOException e) {
			throw e;
		}
	}

	@Override
	public void buscaListaBonsJovens(List<Player> list) throws IOException {
		if (list.getSize() <= 0)
			throw new IOException("The list is empty");

		List<Player> newList = new List<Player>();
		int namesMaxSize = 0;
		for (int i = 0; i < list.getSize(); i++) {
			Player player = list.get(i);
			if (player.getAge() <= 20 && player.getOverall() > 80) {
				newList.addFirst(player);
				if (player.getName().length() >= namesMaxSize)
					namesMaxSize = player.getName().length();
			}
		}
		printPlayers(newList, namesMaxSize);
	}

	private void printPlayers(List<Player> list, int namesMaxSize) {
		StringBuffer text = new StringBuffer();
		Node<Player> buffer = list.getFirstNode();
		while (buffer != null) {
			Player player = buffer.getContent();

			text.append("Name: ").append(player.getName());
			for (int i = player.getName().length(); i < namesMaxSize; i++)
				text.append(" ");

			text.append(" | Age: ").append(String.format("%3d", player.getAge()));
			text.append(" | Overall: ").append(String.format("%3d", player.getOverall()));
			text.append("\r\n");

			buffer = buffer.getNext();
		}
		System.out.println(text);
	}

}
