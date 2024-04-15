package tads;

public class LinkedList<T> implements List<T> {
    private class ListNode<T>{
        T elem;
        ListNode<T> next;
        int large=0;
    }

    private ListNode<T> root;

    @Override
    public void add(T elem){
        ListNode<T> newNode = new ListNode<>();
        newNode.elem = elem;
        newNode.next = root;
        root = newNode;
        newNode.large++;
    }

    @Override
    public void delete(int pos) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

    @Override
    public T get(int pos) {
        ListNode<T> actual = this.root;
        for (int i = 0; i < pos; i++) {
            if (pos==i){
                return actual.elem;
            }else{
                actual = actual.next;
            }
        }
        
    }

    @Override
    public boolean exists(T elem) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'exists'");
    }
}