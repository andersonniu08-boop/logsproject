package project2;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * A generic singly linked list implementation.
 * @author Anderson Niu
 * @param <E> the type of elements stored in the list
 */
public class LinkedList<E> implements Iterable<E> {

    private Node head;
    private int size;

    /**
     * Inner class representing a node.
     */
    protected class Node {
        E data;
        Node next;

        public Node(E data) {
            this.data = data;
            this.next = null;
        }
    }

    /**
     * Constructs an empty list.
     */
    public LinkedList() {
        head = null;
        size = 0;
    }

    /**
     * Adds an element to the end of the list.
     * @param element element to add
     * @throws IllegalArgumentException if element is null
     */
    public void add(E element) {
        if (element == null) {
            throw new IllegalArgumentException("Element cannot be null.");
        }

        Node newNode = new Node(element);

        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }

        size++;
    }

    /**
     * Returns the element at the specified index.
     */
    public E get(int index) {
        checkIndex(index);

        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        return current.data;
    }

    /**
     * Returns the index of the first occurrence of the specified element,
     * or -1 if not found.
     */
    public int indexOf(Object o) {
        Node current = head;
        int index = 0;

        while (current != null) {
            if (o == null) {
                if (current.data == null) return index;
            } else if (o.equals(current.data)) {
                return index;
            }
            current = current.next;
            index++;
        }

        return -1;
    }

    /**
     * Returns true if this list contains the specified element.
     */
    public boolean contains(Object o) {
        return indexOf(o) != -1;
    }

    /**
     * Removes and returns the element at the specified index.
     */
    public E remove(int index) {
        checkIndex(index);

        if (index == 0) {
            E data = head.data;
            head = head.next;
            size--;
            return data;
        }

        Node current = head;
        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }

        Node target = current.next;
        current.next = target.next;

        size--;
        return target.data;
    }

    /**
     * Returns the number of elements in the list.
     */
    public int size() {
        return size;
    }

    /**
     * Returns string representation in format [e1, e2, e3].
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");

        Node current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }

        sb.append("]");
        return sb.toString();
    }

    /**
     * Compares this list with another for equality.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LinkedList)) return false;

        LinkedList<?> other = (LinkedList<?>) o;

        if (this.size != other.size) return false;

        Node currentThis = this.head;
        LinkedList<?>.Node currentOther = other.head;

        while (currentThis != null) {
            if (!currentThis.data.equals(currentOther.data)) {
                return false;
            }
            currentThis = currentThis.next;
            currentOther = currentOther.next;
        }

        return true;
    }

    /**
     * Returns an iterator over elements in the list.
     */
    @Override
    public Iterator<E> iterator() {
        return new LinkedListIterator();
    }

    private class LinkedListIterator implements Iterator<E> {

        private Node current = head;

        @Override
        public boolean hasNext() {
            return current != null;
        }

        @Override
        public E next() {
            if (current == null) {
                throw new NoSuchElementException();
            }

            E data = current.data;
            current = current.next;
            return data;
        }
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of range.");
        }
    }
}