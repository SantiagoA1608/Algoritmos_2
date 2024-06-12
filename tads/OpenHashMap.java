package tads;

import java.util.Iterator;
import functions.HashFunc;

public class OpenHashMap<K, V> implements Map<K, V> {
  private HashFunc<K> hashFunc;
  private Object[] arr;
  private int elems;

  private int abs(int x) {
    if (x < 0) {
      return -x;
    }
    return x;
  }

  public OpenHashMap(HashFunc<K> hashFunc, int expectedSize) {
    this.hashFunc = hashFunc;
    this.arr = new Object[expectedSize * 2 - 1];
  }

  @Override
  public boolean has(K key) {
    int h = this.hashFunc.hash(key);
    int pos = abs(h) % arr.length;
    boolean ret = false;
    LinkedList<Pair<K, V>> list = (LinkedList<Pair<K, V>>) arr[pos];
    if (list == null) {
      return false;

    } else {

      for (Pair<K, V> p : list) {
        if (p.fst.equals(key)) {
          ret = true;
        }
      }
    }
    return ret;
  }

  @Override
  public V get(K key) {
    int h = this.hashFunc.hash(key);
    int pos = abs(h) % arr.length;
    Pair<K, V> ret = new Pair<>();
    LinkedList<Pair<K, V>> list = (LinkedList<Pair<K, V>>) arr[pos];
    if (list == null) {
      return null;
    } else {
      for (Pair<K, V> p : list) {
        if (p.fst.equals(key)) {
          ret = p;
        }
      }
    }
    return ret.snd;
  }

  @Override
  public void set(K key, V value) {
    int h = this.hashFunc.hash(key);
    int pos = abs(h) % arr.length;

    LinkedList<Pair<K, V>> list = (LinkedList<Pair<K, V>>) arr[pos];
    if (list == null) {
      list = new LinkedList<>();
      list.add(new Pair<>(key, value));
      arr[pos] = list;
      elems++;
    } else {
      Pair<K, V> p = new Pair<>(key, value);
      if (list.exists(p)) {
        list.remove(p);
        elems--;
      }

      list.add(p);
      elems++;
    }
  }

  @Override
  public int size() {
    return elems;
  }

  @Override
  public void delete(K key) {
    elems--;
    int h = this.hashFunc.hash(key);
    int pos = abs(h) % arr.length;
    LinkedList<Pair<K, V>> list = (LinkedList<Pair<K, V>>) arr[pos];
    list = new LinkedList<>();
    arr[pos] = list;
    elems = 0;
  }

  @Override
  public Iterator<Pair<K, V>> iterator() {
    LinkedList<Pair<K, V>> itList = new LinkedList<>();
    for (int i = 0; i < arr.length; i++) {
      LinkedList<Pair<K, V>> l = (LinkedList<Pair<K, V>>) arr[i];
      if (l != null) {
        Iterator<Pair<K, V>> it = l.iterator();
        while (it.hasNext()) {
          Pair<K, V> p = it.next();
          itList.add(p);
        }
      }
    }

    return itList.iterator();
  }

}