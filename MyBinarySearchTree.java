import java.util.ArrayList;
import java.util.List;

public class MyBinarySearchTree<T extends Comparable<T>> {
    private static class Node<T> {
        T data;
        Node<T> left;
        Node<T> right;
        Node(T data) {
            this.data = data;
        }
    }
        private Node<T> root;
        private int size;

        public MyBinarySearchTree() {
            root = null;
            size = 0;
        }
        public void insert(T value) {
            if (value == null) {
                throw new IllegalArgumentException("Null values are not allowed in the BST");
            }
            root = insertRecursive(root, value);
        }
        private Node<T> insertRecursive(Node<T> current, T value) {
            if (current == null) {
                size++;
                return new Node<>(value);
            }
            int cmp = value.compareTo(current.data);
            if (cmp < 0) {
                current.left = insertRecursive(current.left, value);
            } else if (cmp > 0) {
                current.right = insertRecursive(current.right, value);
            }
            return current;
        }
        public boolean contains(T value) {
            return containsRecursive(root, value);
        }
        private boolean containsRecursive(Node<T> current,T value) {
            if (current == null) {
                return false;
            }
            int cmp = value.compareTo(current.data);
            if (cmp == 0) {
                return true;
            }
            return cmp < 0
             ? containsRecursive(current.left, value)
              : containsRecursive(current.right, value);
            }
            public void remove(T value) {
                if (value == null) return;
                root = removeRecursive(root,value);
            }
            private Node<T> removeRecursive(Node<T> current, T value) {
                if (current == null) {
                    return null;
                }
                int cmp = value.compareTo(current.data);
                if (cmp < 0) {
                    current.left = removeRecursive(current.left, value);
                } else if (cmp > 0) {
                    current.right = removeRecursive(current.right, value);
                } else {
                    size--;

                    if (current.left == null) {
                        return current.right;
                    } else if (current.right == null) {
                        return current.left;
                    }
                    T smallestValue = findMin(current.right);
                    current.data = smallestValue;
                    size++;
                    current.right = removeRecursive(current.right, smallestValue);
                }
                return current;
            }
            private T findMin(Node<T> node) {
                while (node.left != null) {
                    node = node.left;
                }
                return node.data;
            }
            public int height() {
                return heightRecursive(root);
            }
            private int heightRecursive(Node<T> node) {
                if ( node == null) {
                    return -1;
                }
                return 1 + Math.max(heightRecursive(node.left), heightRecursive(node.right));
            }
            public List<T> inOrderTraversal() {
                List<T> result = new ArrayList<>();
                inOrderRecursive(root, result);
                return result;
            }
            private void inOrderRecursive(Node<T> node, List<T> result) {
                if (node != null) {
                    inOrderRecursive(node.left, result);
                    result.add(node.data);
                    inOrderRecursive(node.right, result);
            }
            }
        
        public int size() {
            return size;
        }
        public boolean isEmpty() {
            return size == 0;
        }
    }

