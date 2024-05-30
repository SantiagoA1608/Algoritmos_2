package tads;

public class AVL<T extends Comparable<T>> implements BST<T> {
  class AVLNode<T> {
    T data;
    AVLNode<T> left = null;
    AVLNode<T> right = null;
    int height = 1;

    AVLNode(T data) {
      this.data = data;
    }

    public T getData() {
      return this.data;
    }

  }

  private AVLNode<T> root = null;
  private int elements = 0;

  public AVLNode<T> getNode() {
    return root;
  }

  public AVLNode<T> goLeft() {
    root = root.left;
    return root;
  }

  public AVLNode<T> goRight() {
    root = root.right;
    return root;
  }

  private int nodeHeight(AVLNode<T> node) {
    if (node == null) {
      return 0;
    } else {
      return node.height;
    }
  }

  private int balanceFactor(AVLNode<T> node) {
    return nodeHeight(node.left) - nodeHeight(node.right);
  }

  private int max(int a, int b) {
    if (a > b) {
      return a;
    }
    return b;
  }

  private AVLNode<T> insertNode(AVLNode<T> node, T data) {
    if (node == null) {
      this.elements++;
      return new AVLNode<T>(data);
    }
    // else
    if (node.data == data) {
      return node;
    }
    // else
    if (data.compareTo(node.data) > 0) {
      node.right = insertNode(node.right, data);
    } else {
      node.left = insertNode(node.left, data);
    }

    node.height = 1 + max(nodeHeight(node.left), nodeHeight(node.right));

    int bF = balanceFactor(node);
    // desbalance derecha-*
    if (bF > 1) {
      // derecha-derecha
      if (data.compareTo(node.right.data) > 0) {
        return leftRotation(node);
      }
      // derecha-izquierda
      else {
        return rightLeftRotation(node);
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
        return leftRightRotation(node);
      }
    }

    return node;
  }

  private AVLNode<T> rightLeftRotation(AVLNode<T> node) {
    node.right = rightRotation(node.right);
    return leftRotation(node);
  }

  private AVLNode<T> leftRightRotation(AVLNode<T> node) {
    node.left = leftRotation(node.left);
    return rightRotation(node);
  }

  private AVLNode<T> rightRotation(AVLNode<T> node) {

    AVLNode<T> y = node.left;
    AVLNode<T> yr = y.right;

    y.right = node;
    node.left = yr;

    node.height = 1 + max(nodeHeight(node.left), nodeHeight(node.right));
    y.height = 1 + max(nodeHeight(y.left), nodeHeight(y.right));

    return y;
  }

  private AVLNode<T> leftRotation(AVLNode<T> node) {

    AVLNode<T> z = node;
    AVLNode<T> y = node.right;

    z.right = y.left;
    y.left = z;

    z.height = 1 + max(nodeHeight(z.left), nodeHeight(z.right));
    y.height = 1 + max(nodeHeight(y.left), nodeHeight(y.right));

    return y;
  }

  @Override
  public void insert(T data) {
    root = insertNode(root, data);
  }

  @Override
  public void remove(T data) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'remove'");
  }

  @Override
  public boolean contains(T data) {
    AVLNode<T> aux = root;
    while (aux != null) {
      if (data.equals(aux.data)) {
        return true;
      }
      if (data.compareTo(aux.data) > 0) {
        aux = aux.right;
      } else {
        aux = aux.left;
      }
    }
    return false;
  }

  @Override
  public int height() {
    return this.nodeHeight(this.root);
  }

  @Override
  public int size() {
    return this.elements;
  }

}