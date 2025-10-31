package controller;

import java.io.IOException;

import model.Player;
import model.lists.List;
import model.lists.Pilha;

public interface IFifaController {
	public Pilha<Player> empilhaBrasileiros(String caminho, String nome) throws IOException;

	public void desmpilhaBonsBrasileiros(Pilha<Player> pilha) throws IOException;

	public List<Player> listaRevelacoes(String caminho, String nome) throws IOException;;

	public void buscaListaBonsJovens(List<Player> list) throws IOException;
}
