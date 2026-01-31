package RumshaAhmedComp254Assignment1;

public class DoublyLinkedList<E> {

    private static class Node<E> {
        private E element;
        private Node<E> prev;
        private Node<E> next;

        public Node(E e, Node<E> p, Node<E> n) {
            element = e;
            prev = p;
            next = n;
        }

        public E getElement() { return element; }
        public Node<E> getPrev() { return prev; }
        public Node<E> getNext() { return next; }
        public void setPrev(Node<E> p) { prev = p; }
        public void setNext(Node<E> n) { next = n; }
    }

    private Node<E> header = new Node<>(null, null, null);
    private Node<E> trailer = new Node<>(null, header, null);
    private int size = 0;

    public DoublyLinkedList() {
        header.setNext(trailer);
    }

    public void addFirst(E e) {
        addBetween(e, header, header.getNext());
    }

    public void addLast(E e) {
        addBetween(e, trailer.getPrev(), trailer);
    }

    private void addBetween(E e, Node<E> predecessor, Node<E> successor) {
        Node<E> newest = new Node<>(e, predecessor, successor);
        predecessor.setNext(newest);
        successor.setPrev(newest);
        size++;
    }

    public void concatenate(DoublyLinkedList<E> other) {
        if (other.isEmpty()) return;

        Node<E> lastL = this.trailer.getPrev();
        Node<E> firstM = other.header.getNext();

        lastL.setNext(firstM);
        firstM.setPrev(lastL);

        this.trailer = other.trailer;
        this.size += other.size;

        other.header.setNext(other.trailer);
        other.trailer.setPrev(other.header);
        other.size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("(");
        Node<E> walk = header.getNext();
        while (walk != trailer) {
            sb.append(walk.getElement());
            walk = walk.getNext();
            if (walk != trailer) sb.append(", ");
        }
        sb.append(")");
        return sb.toString();
    }

    public static void main(String[] args) {
        DoublyLinkedList<String> L = new DoublyLinkedList<>();
        DoublyLinkedList<String> M = new DoublyLinkedList<>();

        L.addLast("A");
        L.addLast("B");

        M.addLast("C");
        M.addLast("D");

        System.out.println("L before: " + L);
        System.out.println("M before: " + M);

        L.concatenate(M);

        System.out.println("After concatenation:");
        System.out.println("L': " + L);
        System.out.println("M (should be empty): " + M);
    }
}
