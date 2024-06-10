package tads;

public class AVL<T extends Comparable<T>> implements BST<T> {

  class Node {
    T data = null;
    Node left = null;
    Node right = null;
    int height = 1;
  }

  private Node root = null;
  private int elements = 0;

  @Override
  public boolean contains(T data) {
    Node aux = root;
    while (aux != null) {
      if (data.equals(aux.data))
        return true;

      if (data.compareTo(aux.data) > 0) {
        aux = aux.right;
      } else
        aux = aux.left;
    }
    return false;
  }

  public boolean isEmpty() {
    return elements == 0;
  }

  @Override
  public void insert(T data) {
    root = insert(root, data);
  }

  @Override
  public void remove(T data) {

  }

  @Override
  public int height() {
    return height(root);
  }

  @Override
  public int size() {
    return elements;
  }

  private int height(Node n) {
    if (n == null)
      return 0;
    else
      return n.height;
  }

  private Node insert(Node node, T data) {
    if (node == null) {
      Node newNode = new Node();
      newNode.data = data;
      elements++;
      return newNode;
    }
    if (data.equals(node.data))
      return node;
    if (data.compareTo(node.data) > 0) {
      node.right = insert(node.right, data);
    } else
      node.left = insert(node.left, data);

    node.height = 1 + max(height(node.left), height(node.right));

    int bF = balanceFactor(node);

    // desbalance derecha-*
    if (bF > 1) {
      // derecha-derecha
      if (data.compareTo(node.right.data) > 0) {
        return leftRotation(node);
      }
      // derecha-izquierda
      else {
        node.right = rightRotation(node.right);
        return leftRotation(node);
      }
    }
    // desbalance izquierda-*
    else if (bF < -1) {
      // izquierda-izquierda
      if (data.compareTo(node.left.data) < 0) {
        return rightRotation(node);
      }
      // izquierda-derecha
      else {
        node.left = leftRotation(node.left);
        return rightRotation(node);
      }
    }
    return node;
  }

  private int max(int a, int b) {
    if (a > b)
      return a;
    else
      return b;
  }

  private int balanceFactor(Node n) {
    return height(n.right) - height(n.left);
  }

  private Node rightRotation(Node z) {

    Node y = z.left;
    Node yr = y.right;

    y.right = z;
    z.left = yr;

    z.height = 1 + max(height(z.left), height(z.right));
    y.height = 1 + max(height(y.left), height(y.right));

    return y;
  }

  private Node leftRotation(Node z) {
    Node y = z.right;
    Node yl = y.left;

    y.left = z;
    z.right = yl;

    z.height = 1 + max(height(z.left), height(z.right));
    y.height = 1 + max(height(y.left), height(y.right));

    return y;
  }

}