package controller;

import java.io.IOException;

import model.lists.List;
import model.lists.Pilha;

public interface IFifaController {
	public Pilha<String> empilhaBrasileiros(String caminho, String nome) throws IOException;

	public void desmpilhaBonsBrasileiros(Pilha<String> pilha) throws IOException;

	public List<String> listaRevelacoes(String caminho, String nome) throws IOException;;

	public void buscaListaBonsJovens(List<String> list) throws IOException;
}
