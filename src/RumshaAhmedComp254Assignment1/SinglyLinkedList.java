package RumshaAhmedComp254Assignment1;

public class SinglyLinkedList<E> {

    static class Node<E> {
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

    private Node<E> head = null;
    private Node<E> tail = null;
    private int size = 0;

    public void addLast(E e) {
        Node<E> newest = new Node<>(e, null);
        if (head == null)
            head = newest;
        else
            tail.setNext(newest);
        tail = newest;
        size++;
    }

    public void swapNodes(Node<E> node1, Node<E> node2) {
        if (node1 == null || node2 == null || node1 == node2) return;

        Node<E> prev1 = null, prev2 = null, current = head;

        while (current != null && (prev1 == null || prev2 == null)) {
            if (current.getNext() == node1) prev1 = current;
            if (current.getNext() == node2) prev2 = current;
            current = current.getNext();
        }

        if (node1 == head) prev1 = null;
        if (node2 == head) prev2 = null;

        if (prev1 != null) prev1.setNext(node2);
        else head = node2;

        if (prev2 != null) prev2.setNext(node1);
        else head = node1;

        Node<E> temp = node1.getNext();
        node1.setNext(node2.getNext());
        node2.setNext(temp);

        if (node1 == tail) tail = node2;
        else if (node2 == tail) tail = node1;
    }

    public Node<E> getHead() { return head; }

    public String toString() {
        StringBuilder sb = new StringBuilder("(");
        Node<E> walk = head;
        while (walk != null) {
            sb.append(walk.getElement());
            walk = walk.getNext();
            if (walk != null) sb.append(", ");
        }
        sb.append(")");
        return sb.toString();
    }

    public static void main(String[] args) {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        list.addLast("A");
        list.addLast("B");
        list.addLast("C");
        list.addLast("D");

        Node<String> nodeB = list.getHead().getNext();
        Node<String> nodeD = nodeB.getNext().getNext();

        System.out.println("Before swap: " + list);
        list.swapNodes(nodeB, nodeD);
        System.out.println("After swap:  " + list);
    }
}