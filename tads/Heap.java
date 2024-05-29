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
    for (int i = 0; i < size; i++) {
      heap[i] = null;
    }
    heapSize = size;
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
      if (maxHeap && childIsGrater(lChild.snd, rChild.snd)) {
        prioChildPos = rightPos;
      } else if (!maxHeap && parentIsGreater(lChild.snd, rChild.snd)) {
        prioChildPos = rightPos;
      }
    }
    Pair<E, P> nodo = (Pair<E, P>) heap[pos];
    Pair<E, P> prioChild = (Pair<E, P>) heap[prioChildPos];

    if (maxHeap && parentIsGreater(nodo.snd, prioChild.snd)) {
      swap(pos, prioChildPos);
      sink(prioChildPos);
    } else if (!maxHeap && childIsGrater(nodo.snd, prioChild.snd)) {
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

    if (maxHeap && parentIsGreater(node.snd, parent.snd)) {
      swap(pos, parentPos);
      siftUp(parentPos);
    } else if (!maxHeap && childIsGrater(node.snd, parent.snd)) {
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
    while (this.heap[i] != null) {
      i++;
    }
    return i - 1;
  }

}
