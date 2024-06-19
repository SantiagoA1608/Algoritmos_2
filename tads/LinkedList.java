package tads;

import java.util.Iterator;

public class LinkedList<T> implements List<T> {
    int cantNodos;
    ListNode root;
    ListNode end;

    class ListNode {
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
        end = null;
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
        if (cantNodos == 2) {

        }
    }

    public void addEnd(T elem) {
        ListNode newNode = new ListNode(elem);
        cantNodos++;

        if (root == null) {
            newNode.next = null;
            end = newNode;
            root = newNode;
        } else {
            end.next = newNode;
            newNode.next = null;
            end = end.next;
        }

    }

    @Override
    public void delete(int pos) {
    }

    public void remove(T data) {
        if (root == null) {
            return;
        }
        if (root.equals(data)) {
            root = null;
        }
        ListNode aux = root;
        while (!aux.next.equals(data)) {
            aux = aux.next;
        }
        if (aux.next == null) {
            return;
        }
        aux.next = aux.next.next;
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

    class LinkedListIterator implements Iterator<T> {

        private ListNode head;

        public LinkedListIterator(ListNode head) {
            this.head = head;
        }

        @Override
        public boolean hasNext() {
            return head != null;
        }

        @Override
        public T next() {
            if (head == null) {
                throw new RuntimeException("la cague");
            }
            T current = head.elem;
            head = head.next;

            return current;

        }

    }

    @Override
    public Iterator<T> iterator() {
        return new LinkedListIterator(root);
    }
}