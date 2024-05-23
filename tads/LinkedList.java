package tads;

public class LinkedList<T> implements List<T> {
    private int cantNodos;
    private ListNode root;

    private class ListNode {
        T elem;
        ListNode next;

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
        ListNode newNode = new ListNode();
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
}