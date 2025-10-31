package controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;

import model.lists.List;
import model.lists.Pilha;
import model.nodes.Node;

public class FifaController implements IFifaController {

	public FifaController() {
		super();
	}

	@Override
	public Pilha<String> empilhaBrasileiros(String caminho, String nome) throws FileNotFoundException, IOException {

		File directory = new File(caminho);
		if (!directory.exists())
			throw new FileNotFoundException("Path " + caminho + " Not Found.");

		File file = new File(directory, nome);
		if (!file.exists())
			throw new FileNotFoundException("File " + nome + " not Found.");

		try {

			Pilha<String> stack = new Pilha<String>();
			FileInputStream fileInputStream = new FileInputStream(file);
			InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream);
			BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
			bufferedReader.readLine();
			String line = bufferedReader.readLine();

			while (line != null) {
				String[] content = line.split(",");
				if (content[5].contains("Brazil"))
					stack.push(line);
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
	public void desmpilhaBonsBrasileiros(Pilha<String> pilha) throws IOException {
		if (pilha.getSize() <= 0)
			throw new IOException("The list is empty");

		// TODO
		int linesQtd = 0;

		List<String> names = new List<String>();
		int namesMaxLength = 0;

		List<String> overalls = new List<String>();
		int overallsMaxLength = 0;

		while (pilha.getFirst() != null) {
			String[] line = pilha.pull().split(",");

			if (Integer.parseInt(line[7]) > 80) {
				names.addLast(line[2]);
				if (line[2].length() > namesMaxLength)
					namesMaxLength = line[2].length();

				overalls.addLast(line[7]);
				if (line[7].length() > overallsMaxLength)
					overallsMaxLength = line[7].length();

				linesQtd++;
			}
		}

		StringBuffer text = new StringBuffer();
		for (int i = 0; i < linesQtd; i++) {
			text.append("Name: ").append(names.getFirst());
			for (int j = names.getFirst().length(); j < namesMaxLength; j++) {
				text.append(" ");
			}
			names.removeFirst();

			text.append(" - Overalls: ").append(overalls.getFirst());
			for (int j = overalls.getFirst().length(); j < overallsMaxLength; j++) {
				text.append(" ");
			}
			overalls.removeFirst();

			text.append("\r\n");
		}
		System.out.println(text.toString());
	}

	@Override
	public List<String> listaRevelacoes(String caminho, String nome) throws FileNotFoundException, IOException {

		File directory = new File(caminho);
		if (!directory.exists())
			throw new FileNotFoundException("Path " + caminho + " Not Found.");

		File file = new File(directory, nome);
		if (!file.exists())
			throw new FileNotFoundException("File " + nome + " not Found.");

		try {

			List<String> list = new List<String>();
			FileInputStream fileInputStream = new FileInputStream(file);
			InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream);
			BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
			bufferedReader.readLine();
			String line = bufferedReader.readLine();

			while (line != null) {
				String[] content = line.split(",");
				if (Integer.parseInt(content[3]) <= 20)
					list.addFirst(line);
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
	public void buscaListaBonsJovens(List<String> list) throws IOException {
		if (list.getSize() <= 0)
			throw new IOException("The list is empty");

		// TODO
		int linesQtd = 0;

		List<String> names = new List<String>();
		int namesMaxLength = 0;

		List<String> ages = new List<String>();
		int agesMaxLength = 0;

		List<String> overalls = new List<String>();
		int overallsMaxLength = 0;

		Node<String> buffer = list.getFirstNode();
		while (buffer != null) {
			String[] line = buffer.getContent().split(",");
			buffer = buffer.getNext();

			if (Integer.parseInt(line[7]) > 80 && Integer.parseInt(line[3]) <= 20) {
				names.addLast(line[2]);
				if (line[2].length() > namesMaxLength)
					namesMaxLength = line[2].length();

				ages.addLast(line[3]);
				if (line[3].length() > agesMaxLength)
					agesMaxLength = line[3].length();

				overalls.addLast(line[7]);
				if (line[7].length() > overallsMaxLength)
					overallsMaxLength = line[7].length();

				linesQtd++;
			}
		}

		StringBuffer text = new StringBuffer();
		for (int i = 0; i < linesQtd; i++) {
			text.append("Name: ").append(names.getFirst());
			for (int j = names.getFirst().length(); j < namesMaxLength; j++) {
				text.append(" ");
			}
			names.removeFirst();

			text.append(" - Age: ").append(ages.getFirst());
			for (int j = ages.getFirst().length(); j < agesMaxLength; j++) {
				text.append(" ");
			}
			ages.removeFirst();

			text.append(" - Overalls: ").append(overalls.getFirst());
			for (int j = overalls.getFirst().length(); j < overallsMaxLength; j++) {
				text.append(" ");
			}
			overalls.removeFirst();

			text.append("\r\n");
		}
		System.out.println(text.toString());
	}
}
