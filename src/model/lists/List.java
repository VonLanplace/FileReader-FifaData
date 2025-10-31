package model.lists;

import model.nodes.Node;

/**
 * A simple singly linked list implementation that stores elements in a linear
 * sequence. This list maintains references to the first node and allows
 * traversal through subsequent nodes. * @param <T> the type of elements stored
 * in this list, which must implement Comparable
 * 
 * @author Lucas Sartorelli
 * @version 1.0
 * @see ILista
 * @see Node
 */
public class List<T> implements ILista<T> {

	private int size;
	private Node<T> first;

	/**
	 * Constructs an empty {@code SimpleList}. The list is initialized with a size
	 * of 0 and a null reference for the first node.
	 */
	public List() {
		super();
		this.size = 0;
		this.first = null;
	}

	/**
	 * Returns the current size of the list. This method provides direct access to
	 * the size field. * @return the number of elements in the list
	 */
	public int getSize() {
		return size;
	}

	/**
	 * Sets the size of the list to the specified value. This protected method is
	 * intended for internal use by list implementations to manage the size counter
	 * during bulk operations or internal restructuring. * @param size the new size
	 * value for the list
	 * 
	 * @throws IllegalArgumentException if the specified size is negative
	 */
	public void setSize(int size) {
		if (size < 0)
			throw new IllegalArgumentException("Size cannot be negative: " + size);
		this.size = size;
	}

	/**
	 * Sets the reference to the first node (head) of the list. This protected
	 * method is used internally to update the list's head reference during
	 * operations that modify the beginning of the list. * @param first the node to
	 * be set as the first node of the list
	 */
	protected void setFirst(Node<T> first) {
		this.first = first;
	}

	/**
	 * Tests if this list contains no elements. * @return {@code true} if this list
	 * contains no elements (i.e., its size is 0), {@code false} otherwise
	 */
	@Override
	public boolean isEmpty() {
		return this.first == null;
	}

	/**
	 * Returns the number of elements in this list. * @return the number of elements
	 * (the size) in this list
	 */
	@Override
	public int size() {
		return this.size;
	}

	/**
	 * Returns the content of the first element in this list. * @return the first
	 * element in this list, or {@code null} if the list is empty
	 */
	@Override
	public T getFirst() {
		if (this.first == null)
			return null;
		else
			return first.getContent();
	}

	/**
	 * Returns the first node (head) in this list. * @return the first {@code Node}
	 * in this list, which may be {@code null} if the list is empty
	 */
	@Override
	public Node<T> getFirstNode() {
		return this.first;
	}

	/**
	 * Returns the content of the last element in this list. * @return the last
	 * element in this list
	 * 
	 * @throws IllegalStateException if this list is empty
	 */
	@Override
	public T getLast() throws IllegalStateException {
		return getLastNode().getContent();
	}

	/**
	 * Returns the last node (tail) in this list. * @return the last {@code Node} in
	 * this list
	 * 
	 * @throws IllegalStateException if this list is empty
	 */
	@Override
	public Node<T> getLastNode() throws IllegalStateException {
		if (isEmpty())
			throw new IllegalStateException("The list is Empty");

		Node<T> buffer = this.first;
		while (buffer.getNext() != null)
			buffer = buffer.getNext();

		return buffer;
	}

	/**
	 * Returns the element content at the specified position in this list. * @param
	 * index the zero-based index of the element to return
	 * 
	 * @return the element content at the specified position in this list
	 * @throws IllegalStateException     if this list is empty
	 * @throws IndexOutOfBoundsException if the index is out of range (index < 0 ||
	 *                                   index >= size())
	 */
	@Override
	public T get(int index) throws IllegalStateException, IndexOutOfBoundsException {
		return getNode(index).getContent();
	}

	/**
	 * Returns the node at the specified position in this list. * @param index the
	 * zero-based index of the node to return
	 * 
	 * @return the {@code Node} at the specified position in this list
	 * @throws IllegalStateException     if this list is empty
	 * @throws IndexOutOfBoundsException if the index is out of range (index < 0 ||
	 *                                   index >= size())
	 */
	@Override
	public Node<T> getNode(int index) throws IllegalStateException, IndexOutOfBoundsException {
		if (isEmpty())
			throw new IllegalStateException("The list is Empty");

		if (index < 0 || index >= this.size)
			throw new IndexOutOfBoundsException("Index " + index + " out of bounds. List size: " + this.size);

		Node<T> buffer = this.first;
		for (int i = 0; i < index; i++)
			buffer = buffer.getNext();

		return buffer;
	}

	/**
	 * Inserts the specified content at the beginning of this list. * @param content
	 * the content to be prepended to this list
	 * 
	 * @throws IllegalArgumentException if the specified content is {@code null}
	 */
	@Override
	public void addFirst(T content) throws IllegalArgumentException {
		if (content == null)
			throw new IllegalArgumentException("The content cannot be null");

		if (isEmpty())
			this.first = new Node<T>(content);
		else
			this.first = new Node<T>(content, this.first);

		this.size++;
	}

	/**
	 * Appends the specified content to the end of this list. * @param content the
	 * content to be appended to the end of the list
	 * 
	 * @throws IllegalArgumentException if the specified content is {@code null}
	 */
	@Override
	public void addLast(T content) {
		if (content == null)
			throw new IllegalArgumentException("The content cannot be null");

		if (isEmpty())
			this.first = new Node<T>(content);
		else
			getLastNode().setNext(new Node<T>(content));

		this.size++;
	}

	/**
	 * Inserts the specified content at the specified position in this list. Shifts
	 * the element currently at that position (if any) and any subsequent elements
	 * to the right (adds one to their indices). * @param content the content to be
	 * inserted
	 * 
	 * @param index the zero-based index at which the specified content is to be
	 *              inserted
	 * @throws IllegalArgumentException  if the specified content is {@code null}
	 * @throws IndexOutOfBoundsException if the index is out of range (index < 0 ||
	 *                                   index > size())
	 */
	@Override
	public void add(T content, int index) {
		if (content == null)
			throw new IllegalArgumentException("The content cannot be null");

		if (index < 0 || index > this.size)
			throw new IndexOutOfBoundsException("Index " + index + " out of bounds. List size: " + this.size);

		if (isEmpty() || index == 0)
			addFirst(content);
		else if (index == this.size)
			addLast(content);
		else {
			Node<T> previousNode = getNode(index - 1);
			Node<T> newNode = new Node<T>(content, previousNode.getNext());
			previousNode.setNext(newNode);
			this.size++;
		}
	}

	/**
	 * Removes the first element from this list. If the list is empty, this method
	 * performs no action.
	 */
	@Override
	public void removeFirst() {
		if (isEmpty())
			return;

		Node<T> oldNode = this.first;
		this.first = oldNode.getNext();
		oldNode.clearNode();
		this.size--;
	}

	/**
	 * Removes the last element from this list. If the list is empty, this method
	 * performs no action.
	 */
	@Override
	public void removeLast() {
		if (isEmpty())
			return;

		if (this.size == 1) {
			this.first.clearNode();
			this.first = null;
		} else {
			// Find the node before the last one (at size - 2)
			Node<T> previousNode = getNode(this.size - 2);
			previousNode.getNext().clearNode(); // Clear the last node
			previousNode.setNext(null); // Set the new last node's next to null
		}
		this.size--;
	}

	/**
	 * Removes the element at the specified position in this list. Shifts any
	 * subsequent elements to the left (subtracts one from their indices). * @param
	 * index the zero-based index of the element to be removed
	 * 
	 * @throws IndexOutOfBoundsException if the index is out of range (index < 0 ||
	 *                                   index >= size())
	 */
	@Override
	public void remove(int index) {
		if (isEmpty())
			return;

		if (index < 0 || index >= this.size)
			throw new IndexOutOfBoundsException("Index " + index + " out of bounds. List size: " + this.size);

		if (index == 0)
			removeFirst();
		else if (index == this.size - 1)
			removeLast();
		else {
			Node<T> previousNode = getNode(index - 1);
			Node<T> oldNode = previousNode.getNext();
			previousNode.setNext(oldNode.getNext());
			oldNode.clearNode();
			this.size--;
		}
	}

	/**
	 * Returns a string representation of this list. The string representation
	 * consists of a list of the elements enclosed in brackets ({@code "[\r\n"}) and
	 * ({@code "\r\n]"}), with each element on a new line and indented. * @return a
	 * string representation of the list
	 */
	@Override
	public String toString() {
		if (isEmpty())
			return "[]";

		StringBuffer text = new StringBuffer("[\r\n");
		Node<T> buffer = this.first;

		while (buffer != null) {
			text.append("\t").append(buffer.toString()).append("\r\n");
			buffer = buffer.getNext();
		}

		text.append("]");
		return text.toString();
	}

	/**
	 * Returns {@code true} if this list contains the specified element. The check
	 * for content equality is performed by calling the {@code equals()} method of
	 * the {@code Node} object with the content provided. * @param content element
	 * whose presence in this list is to be tested
	 * 
	 * @return {@code true} if this list contains the specified element,
	 *         {@code false} otherwise
	 * @throws IllegalArgumentException if the specified content is {@code null}
	 */
	@Override
	public boolean contains(T content) {
		if (content == null)
			throw new IllegalArgumentException("The content cannot be null");

		Node<T> buffer = this.first;
		while (buffer != null) {
			if (buffer.getContent().equals(content))
				return true;
			buffer = buffer.getNext();
		}
		return false;
	}

	/**
	 * Removes all of the elements from this list. The list will be empty after this
	 * call returns (its size will be 0). All nodes in the list are cleared.
	 */
	@Override
	public void clear() {
		Node<T> buffer = this.first;
		Node<T> nextNode;
		while (buffer != null) {
			nextNode = buffer.getNext();
			buffer.clearNode();
			buffer = nextNode;
		}
		this.size = 0;
	}

}
