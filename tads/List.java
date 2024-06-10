package tads;

public interface List<T> {
    public void add(T elem);

    public void delete(int pos);

    public T get(int pos);

    public boolean exists(T elem);

    public Iterable<T> elem();

    public LinkedList<T> merge(LinkedList<T> lista);
}
