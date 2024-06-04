package tads;

public class Heap<E, P extends Comparable<P>> implements PriorityQueue<E, P> {
  private Object[] heap;
  private int heapSize;
  private boolean maxHeap;

  class Pair<E, P> {
    E fst;
    P snd;

    Pair(E fst, P snd) {
      this.fst = fst;
      this.snd = snd;
    }
  }

  public Heap(int size, boolean minHeap) {
    heap = new Object[size];
    for (int i = 0; i < size; i++) {
      heap[i] = null;
    }
    heapSize = 0;
    maxHeap = !minHeap;
  }

  @Override
  public void push(E element, P priority) {
    heapSize++;
    if (heap.length <= heapSize) {
      Object[] newHeap = new Object[heap.length * 2];
      for (int i = 1; i < heap.length; i++) {
        newHeap[i] = heap[i];
      }
      heap = newHeap;
    }

    Pair<E, P> pair = new Pair<E, P>(element, priority);
    heap[heapSize] = pair;

    siftUp(heapSize);
  }

  public void sink(int pos) {
    int prioChildPos = pos * 2;
    int rightPos = pos * 2 + 1;
    if (prioChildPos > heapSize) {
      return;
    }
    if (rightPos <= heapSize) { // Me fijo cual de los dos tiene prioridad mas alta para subirlo separando los
                                // casos de max y min heap
      Pair<E, P> rChild = (Pair<E, P>) heap[rightPos];
      Pair<E, P> lChild = (Pair<E, P>) heap[prioChildPos];
      if (maxHeap && lChild.snd.compareTo(rChild.snd) < 0) {
        prioChildPos = rightPos;
      } else if (!maxHeap && lChild.snd.compareTo(rChild.snd) > 0) {
        prioChildPos = rightPos;
      }
    }
    Pair<E, P> nodo = (Pair<E, P>) heap[pos];
    Pair<E, P> prioChild = (Pair<E, P>) heap[prioChildPos];

    if (maxHeap && nodo.snd.compareTo(prioChild.snd) < 0) {
      swap(pos, prioChildPos);
      sink(prioChildPos);
    } else if (!maxHeap && nodo.snd.compareTo(prioChild.snd) > 0) {
      swap(pos, prioChildPos);
      sink(prioChildPos);
    }
  }

  public void siftUp(int pos) {
    int parentPos = pos / 2;
    if (parentPos < 1) {
      return;
    }

    Pair<E, P> parent = (Pair<E, P>) heap[parentPos];
    Pair<E, P> node = (Pair<E, P>) heap[pos];

    if (node == null) {
      throw new RuntimeException("hijo no existe, pos:" + pos);
    }
    if (parent == null) {
      throw new RuntimeException("padre no existe, pos: " + pos);
    }
    if (maxHeap && node.snd.compareTo(parent.snd) > 0) {
      swap(pos, parentPos);
      siftUp(parentPos);
    } else if (!maxHeap && node.snd.compareTo(parent.snd) < 0) {
      swap(pos, parentPos);
      siftUp(parentPos);
    }
  }

  private void swap(int a, int b) {
    Object aux = heap[a];
    heap[a] = heap[b];
    heap[b] = aux;
  }

  private boolean parentIsGreater(P child, P parent) {
    return parent.compareTo(child) > 0;
  }

  private boolean childIsGrater(P child, P parent) {
    return parent.compareTo(child) < 0;
  }

  @Override
  public E pop() {
    E dato = top();
    heap[1] = heap[heapSize];
    heap[heapSize] = null;
    heapSize--;
    sink(1);
    return dato;
  }

  @Override
  public E top() {
    return (E) ((Pair<E, P>) heap[1]).fst;
  }

  @Override
  public boolean isEmpty() {
    return heap[1] == null;
  }

  @Override
  public int size() {
    int i = 1;
    while (heap[i] != null) {
      i++;
    }
    return i - 1;
  }

}
