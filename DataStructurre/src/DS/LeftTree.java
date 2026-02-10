package DS;

public class LeftTree<T extends Comparable<T>> implements Tree<T> {

    private Node<T> root;

    static class Node<T> {
        T data;
        Node<T> left;

        Node(T data) {
            this.data = data;
        }
    }

    @Override
    public void add(T data) {
        if (root == null) {
            root = new Node<>(data);
        } else {
            Node<T> cur = root;
            while (cur.left != null) {
                cur = cur.left;
            }
            cur.left = new Node<>(data);
        }
    }

    @Override
    public boolean update(T oldData, T newData) {
        Node<T> cur = root;
        while (cur != null) {
            if (cur.data.equals(oldData)) {
                cur.data = newData;
                return true;
            }
            cur = cur.left;
        }
        return false;
    }

    @Override
    public boolean delete(T data) {
        if (root == null)
            return false;
        if (root.data.equals(data)) {
            root = root.left;
            return true;
        }
        return false;
    }

    @Override
    public boolean search(T data) {
        Node<T> cur = root;
        while (cur != null) {
            if (cur.data.equals(data))
                return true;
            cur = cur.left;
        }
        return false;
    }

    public void inorder() {
        inorderTraversal(root);
        System.out.println();
    }

    private void inorderTraversal(Node<T> node) {
        if (node == null) return;

        inorderTraversal(node.left);
        System.out.print(node.data + " ");
    }

    public void preorder() {
        preorderTraversal(root);
        System.out.println();
    }

    private void preorderTraversal(Node<T> node) {
        if (node == null) return;

        System.out.print(node.data + " ");
        preorderTraversal(node.left);
    }

    public T findMin() {
        if (root == null) return null;

        T min = root.data;
        Node<T> cur = root;

        while (cur != null) {
            if (cur.data.compareTo(min) < 0) {
                min = cur.data;
            }
            cur = cur.left;
        }
        return min;
    }

    public T findMax() {
        if (root == null) return null;

        T max = root.data;
        Node<T> cur = root;

        while (cur != null) {
            if (cur.data.compareTo(max) > 0) {
                max = cur.data;
            }
            cur = cur.left;
        }
        return max;
    }

    public T successor(T data) {
        Node<T> cur = root;

        while (cur != null) {
            if (cur.data.equals(data)) {
                return (cur.left != null) ? cur.left.data : null;
            }
            cur = cur.left;
        }
        return null;
    }

    @Override
    public String print() {
        StringBuilder sb = new StringBuilder("[");
        Node<T> cur = root;
        while (cur != null) {
            sb.append(cur.data).append(", ");
            cur = cur.left;
        }
        if (sb.length() > 1)
            sb.setLength(sb.length() - 2);
        sb.append("]");
        return sb.toString();
    }
}
