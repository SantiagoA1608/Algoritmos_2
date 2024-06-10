package tads;

import java.util.Iterator;

public class LinkedList<T> implements List<T> {
    private int cantNodos;
    private ListNode root;

    private class ListNode {
        T elem;
        ListNode next;

        public ListNode(T d) {
            elem = d;
            next = null;
        }
    }

    public LinkedList() {
        cantNodos = 0;
        root = null;
    }

    public int size() {
        return cantNodos;
    }

    @Override
    public void add(T elem) {
        ListNode newNode = new ListNode(elem);
        cantNodos++;
        if (root == null) {
            newNode.elem = elem;
        }
        newNode.next = root;
        root = newNode;
    }

    @Override
    public void delete(int pos) {
        ListNode posi = this.root;
        for (int i = 0; i < pos; i++) {

        }
    }

    @Override
    public LinkedList<T> merge(LinkedList<T> b) {
        LinkedList<T> a = this;
        for (int i = 0; i < b.size(); i++) {
            a.add(b.get(i));
        }
        return a;
    }

    @Override
    public T get(int pos) {
        ListNode actual = this.root;
        if (pos <= cantNodos) {
            for (int i = 0; i < pos; i++) {
                if (pos == i) {
                    return actual.elem;
                } else {
                    actual = actual.next;
                }
            }
        }
        return actual.elem;
    }

    @Override
    public boolean exists(T elem) {
        ListNode actual = this.root;
        for (int i = 0; i < cantNodos; i++) {
            if (elem == actual.elem) {
                return true;
            } else {
                actual = actual.next;
            }
        }
        return false;

    }

    @Override
    public Iterable<T> data() {
        return new Iterable<T>() {

            @Override
            public Iterator<T> iterator() {
                return new LinkedListIterator();
            }

        };
    }

    class LinkedListIterator implements Iterator<T> {

        private ListNode head;
        int nodesLeft;

        public LinkedListIterator() {
            this.head = head;
            this.nodesLeft = cantNodos;
        }

        @Override
        public boolean hasNext() {
            return nodesLeft > 0;
        }

        @Override
        public T next() {
            while (head != null) {
                T current = head.elem;
                head = head.next;

                nodesLeft--;
                return current;
            }
            return null;
        }

    }
}