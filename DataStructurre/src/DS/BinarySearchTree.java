package DS;

public class BinarySearchTree<T extends Comparable<T>> implements Tree<T> {

    private Node<T> root;

    static class Node<T> {
        T data;
        Node<T> left;
        Node<T> right;

        Node(T data) {
            this.data = data;
        }
    }

    @Override
    public void add(T data) {
        root = insert(root, data);
    }

    private Node<T> insert(Node<T> node, T data) {
        if (node == null)
            return new Node<>(data);

        int cmp = data.compareTo(node.data);

        if (cmp < 0) {
            node.left = insert(node.left, data);
        } else if (cmp > 0) {
            node.right = insert(node.right, data);
        }
        return node;
    }

    @Override
    public boolean update(T oldData, T newData) {
        if (search(oldData)) {
            delete(oldData);
            add(newData);
            return true;
        }
        return false;
    }

    @Override
    public boolean delete(T data) {
        if (!search(data))
            return false;
        root = deleteNode(root, data);
        return true;
    }

    private Node<T> deleteNode(Node<T> node, T data) {
        if (node == null)
            return null;

        int cmp = data.compareTo(node.data);

        if (cmp < 0) {
            node.left = deleteNode(node.left, data);
        } else if (cmp > 0) {
            node.right = deleteNode(node.right, data);
        } else {
            if (node.left == null)
                return node.right;
            if (node.right == null)
                return node.left;

            Node<T> min = findMinNode(node.right);
            node.data = min.data;
            node.right = deleteNode(node.right, min.data);
        }
        return node;
    }

    private Node<T> findMinNode(Node<T> node) {
        while (node.left != null)
            node = node.left;
        return node;
    }

    @Override
    public boolean search(T data) {
        Node<T> cur = root;
        while (cur != null) {
            int cmp = data.compareTo(cur.data);
            if (cmp == 0)
                return true;
            cur = (cmp < 0) ? cur.left : cur.right;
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
        inorderTraversal(node.right);
    }

    public void preorder() {
        preorderTraversal(root);
        System.out.println();
    }

    private void preorderTraversal(Node<T> node) {
        if (node == null) return;

        System.out.print(node.data + " ");
        preorderTraversal(node.left);
        preorderTraversal(node.right);
    }

    public T findMin() {
        if (root == null) return null;
        return findMinNode(root).data;
    }

    public T findMax() {
        if (root == null) return null;

        Node<T> cur = root;
        while (cur.right != null) {
            cur = cur.right;
        }
        return cur.data;
    }

    public T successor(T data) {
        Node<T> cur = root;
        Node<T> succ = null;

        while (cur != null) {
            int cmp = data.compareTo(cur.data);

            if (cmp < 0) {
                succ = cur;
                cur = cur.left;
            } else if (cmp > 0) {
                cur = cur.right;
            } else {
                if (cur.right != null) {
                    return findMinNode(cur.right).data;
                }
                break;
            }
        }
        return succ != null ? succ.data : null;
    }

    @Override
    public String print() {
        StringBuilder sb = new StringBuilder("[");
        inorderPrint(root, sb);
        if (sb.length() > 1)
            sb.setLength(sb.length() - 2);
        sb.append("]");
        return sb.toString();
    }

    private void inorderPrint(Node<T> node, StringBuilder sb) {
        if (node == null)
            return;
        inorderPrint(node.left, sb);
        sb.append(node.data).append(", ");
        inorderPrint(node.right, sb);
    }
}
