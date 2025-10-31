package model.lists;

import model.nodes.Node;

/**
 * Defines the contract for a linked list implementation that stores comparable
 * elements. This interface provides methods for basic list operations including
 * insertion, retrieval, and removal of elements at various positions in the
 * list, as well as checking for element presence and clearing the list.
 * * @param <T> the type of elements stored in this list, which must implement
 * Comparable
 * 
 * @see Node
 */
public interface ILista<T> {

	/**
	 * Tests whether this list contains no elements.
	 *
	 * @return {@code true} if this list contains no elements (i.e., its size is 0),
	 *         {@code false} otherwise
	 */
	public boolean isEmpty();

	/**
	 * Returns the number of elements in this list.
	 *
	 * @return the number of elements (the size) in this list
	 */
	public int size();

	/**
	 * Returns the element content at the specified position in this list.
	 *
	 * @param index the zero-based index of the element to return
	 * @return the element content at the specified position
	 * @throws IndexOutOfBoundsException if the index is out of range (index < 0 ||
	 *                                   index >= size())
	 * @throws IllegalStateException     if the list is empty
	 */
	public T get(int index) throws IndexOutOfBoundsException, IllegalStateException;

	/**
	 * Returns the node object at the specified position in this list.
	 *
	 * @param index the zero-based index of the node to return
	 * @return the node object at the specified position
	 * @throws IndexOutOfBoundsException if the index is out of range (index < 0 ||
	 *                                   index >= size())
	 * @throws IllegalStateException     if the list is empty
	 */
	public Object getNode(int index) throws IndexOutOfBoundsException, IllegalStateException;

	/**
	 * Returns the content of the first element (head) in this list.
	 *
	 * @return the first element content in this list
	 * @throws IllegalStateException if the list is empty
	 */
	public T getFirst() throws IllegalStateException;

	/**
	 * Returns the first node object (head) in this list.
	 *
	 * @return the first node object in this list
	 * @throws IllegalStateException if the list is empty
	 */
	public Object getFirstNode() throws IllegalStateException;

	/**
	 * Returns the content of the last element (tail) in this list.
	 *
	 * @return the last element content in this list
	 * @throws IllegalStateException if the list is empty
	 */
	public T getLast() throws IllegalStateException;

	/**
	 * Returns the last node object (tail) in this list.
	 *
	 * @return the last node object in this list
	 * @throws IllegalStateException if the list is empty
	 */
	public Object getLastNode() throws IllegalStateException;

	/**
	 * Inserts the specified element content at the beginning (head) of this list.
	 *
	 * @param content the element content to be prepended to the list
	 * @throws IllegalArgumentException if the specified element is {@code null}
	 */
	public void addFirst(T content) throws IllegalArgumentException;

	/**
	 * Appends the specified element content to the end (tail) of this list.
	 *
	 * @param content the element content to be appended to the list
	 * @throws IllegalArgumentException if the specified element is {@code null}
	 */
	public void addLast(T content) throws IllegalArgumentException;

	/**
	 * Inserts the specified element content at the specified position in this list.
	 * Shifts the element currently at that position (if any) and any subsequent
	 * elements to the right (adds one to their indices).
	 *
	 * @param content the element content to be inserted
	 * @param index   the zero-based index at which the specified element is to be
	 *                inserted
	 * @throws IllegalArgumentException  if the specified element is {@code null}
	 * @throws IndexOutOfBoundsException if the index is out of range (index < 0 ||
	 *                                   index > size())
	 */
	public void add(T content, int index) throws IllegalArgumentException, IndexOutOfBoundsException;

	/**
	 * Removes the first element (head) from this list. Implementations must specify
	 * behavior when the list is empty.
	 */
	public void removeFirst();

	/**
	 * Removes the last element (tail) from this list. Implementations must specify
	 * behavior when the list is empty.
	 */
	public void removeLast();

	/**
	 * Removes the element at the specified position in this list. Shifts any
	 * subsequent elements to the left (subtracts one from their indices).
	 *
	 * @param index the zero-based index of the element to be removed
	 * @throws IndexOutOfBoundsException if the index is out of range (index < 0 ||
	 *                                   index >= size())
	 */
	public void remove(int index) throws IndexOutOfBoundsException;

	/**
	 * Returns {@code true} if this list contains the specified element content.
	 *
	 * @param content element content whose presence in this list is to be tested
	 * @return {@code true} if this list contains the specified element,
	 *         {@code false} otherwise
	 * @throws IllegalArgumentException if the specified content is {@code null}
	 */
	public boolean contains(T content) throws IllegalArgumentException;

	/**
	 * Removes all of the elements from this list. The list will be empty after this
	 * call returns.
	 */
	public void clear();

}
