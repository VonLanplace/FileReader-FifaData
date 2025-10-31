package model.lists;

import model.nodes.Node;

public class Pilha<T extends Comparable<T>> {

	private Node<T> first;
	private int size;

	public Pilha() {
		this.first = null;
		this.size = 0;
	}

	public Node<T> getFirst() {
		return first;
	}

	public void setFirst(Node<T> first) {
		this.first = first;
	}

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}

	public void push(T content) throws IllegalArgumentException {
		if (content == null || content.equals(""))
			throw new IllegalArgumentException("The content cannot be empty!");

		Node<T> newNode = new Node<T>(content, this.first);
		this.first = newNode;
		this.size++;
	}

	public T pull() throws IllegalAccessError {
		if (this.first != null) {
			Node<T> buffer = this.first;
			this.first = this.first.getNext();
			this.size--;
			return buffer.getContent();
		} else {
			throw new IllegalAccessError("Empty Stack");
		}
	}

	@Override
	public String toString() {
		if (this.first == null)
			return "[]";

		StringBuffer text = new StringBuffer("[\r\n");
		Node<T> buffer = this.first;
		while (buffer != null) {
			text.append("\t").append(buffer.toString()).append("\r\n");
		}
		text.append("]");
		return text.toString();
	}
}
