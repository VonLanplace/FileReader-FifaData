package model.nodes;

/**
 * Represents a node in a linked list data structure. Each node contains data of
 * type T and a reference to the next node in the sequence.
 * 
 * @param <T> the type of data stored in this node, which must implement
 *            Comparable
 */
public class Node<T> {
	private T content;
	private Node<T> next;

	/**
	 * Constructs an empty node with null content and null next reference.
	 */
	public Node() {
		super();
	}

	/**
	 * Constructs a node with the specified content and next node reference.
	 *
	 * @param content the data to be stored in this node
	 * @param next    the next node in the linked list sequence
	 */
	public Node(T content, Node<T> next) {
		this.content = content;
		this.next = next;
	}

	/**
	 * Constructs a node with the specified content and null next reference.
	 *
	 * @param content the data to be stored in this node
	 */
	public Node(T content) {
		this(content, null);
	}

	/**
	 * Sets the reference to the next node in the linked list.
	 *
	 * @param next the node to be set as the next node
	 */
	public void setNext(Node<T> next) {
		this.next = next;
	}

	/**
	 * Returns the reference to the next node in the linked list.
	 *
	 * @return the next node in the sequence, or null if this is the last node
	 */
	public Node<T> getNext() {
		return next;
	}

	/**
	 * Sets the content data for this node.
	 *
	 * @param content the data to be stored in this node
	 */
	public void setContent(T content) {
		this.content = content;
	}

	/**
	 * Returns the content data stored in this node.
	 *
	 * @return the data stored in this node
	 */
	public T getContent() {
		return content;
	}

	/**
	 * Clears this node by setting both content and next reference to null. This
	 * effectively detaches the node from the linked list and removes its data.
	 */
	public void clearNode() {
		this.content = null;
		this.next = null;
	}

	/**
	 * Returns a string representation of this node's content.
	 *
	 * @return a string representation of the content stored in this node
	 */
	@Override
	public String toString() {
		return this.content.toString();
	}

}
