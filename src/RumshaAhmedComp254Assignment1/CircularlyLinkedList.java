package RumshaAhmedComp254Assignment1;

public class CircularlyLinkedList<E> implements Cloneable {

    private static class Node<E> {
        private E element;
        private Node<E> next;

        public Node(E e, Node<E> n) {
            element = e;
            next = n;
        }

        public E getElement() { return element; }
        public Node<E> getNext() { return next; }
        public void setNext(Node<E> n) { next = n; }
    }

    private Node<E> tail = null;
    private int size = 0;

    public void addLast(E e) {
        Node<E> newest = new Node<>(e, null);
        if (tail == null) {
            newest.setNext(newest);
            tail = newest;
        } else {
            newest.setNext(tail.getNext());
            tail.setNext(newest);
            tail = newest;
        }
        size++;
    }

    @Override
    public CircularlyLinkedList<E> clone() {
        CircularlyLinkedList<E> other = new CircularlyLinkedList<>();
        if (size == 0) return other;

        Node<E> walk = tail.getNext();
        for (int i = 0; i < size; i++) {
            other.addLast(walk.getElement());
            walk = walk.getNext();
        }
        return other;
    }

    public String toString() {
        if (size == 0) return "()";
        StringBuilder sb = new StringBuilder("(");
        Node<E> walk = tail.getNext();
        for (int i = 0; i < size; i++) {
            sb.append(walk.getElement());
            walk = walk.getNext();
            if (i < size - 1) sb.append(", ");
        }
        sb.append(")");
        return sb.toString();
    }

    public static void main(String[] args) {
        CircularlyLinkedList<String> list = new CircularlyLinkedList<>();
        list.addLast("A");
        list.addLast("B");
        list.addLast("C");

        CircularlyLinkedList<String> clone = list.clone();

        System.out.println("Original: " + list);
        System.out.println("Clone:    " + clone);
    }
}