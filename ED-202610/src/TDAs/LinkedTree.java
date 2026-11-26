package TDAs;



import java.util.ArrayList;
import java.util.List;

public class LinkedTree<E> {


    protected static class Node<E> implements Position<E> {
        private E element;
        private Node<E> parent;
        private List<Node<E>> children;

        public Node(E e, Node<E> p) {
            this.element = e;
            this.parent = p;
            this.children = new ArrayList<>();
        }

        @Override
        public E getElement() {
            return element;
        }

        public Node<E> getParent() { return parent; }
        public List<Node<E>> getChildren() { return children; }
    }

    private Node<E> root;
    private int size;

    public LinkedTree() {
        root = null;
        size = 0;
    }

    public Position<E> addRoot(E element) {
        if (root != null) throw new IllegalStateException("El árbol ya tiene raíz");
        root = new Node<>(element, null);
        size++;
        return root;
    }

    public Position<E> addChild(Position<E> p, E element) {
        Node<E> parent = validate(p);
        Node<E> child = new Node<>(element, parent);
        parent.getChildren().add(child);
        size++;
        return child;
    }

    public Iterable<Position<E>> children(Position<E> p) {
        Node<E> node = validate(p);
        // Retornamos una copia o vista de los hijos casteados a Position
        return new ArrayList<>(node.getChildren());
    }

    public void remove(Position<E> p) {
        Node<E> node = validate(p);
        if (node.getParent() != null) {
            node.getParent().getChildren().remove(node);
        } else {
            root = null; // Eliminando la raíz
        }
        size--;
    }

    private Node<E> validate(Position<E> p) {
        if (!(p instanceof Node)) throw new IllegalArgumentException("Posición inválida");
        return (Node<E>) p;
    }
}