package DS;

import java.util.ArrayList;
import java.util.List;

public class BinaryTree<T extends Comparable<T>> implements Tree<T> {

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
		root = addNode(root, data);
	}

	private Node<T> addNode(Node<T> node, T data) {
		if (node == null)
			return new Node<>(data);

		if (node.left == null) {
			node.left = new Node<>(data);
		} else if (node.right == null) {
			node.right = new Node<>(data);
		} else {
			addNode(node.left, data);
		}
		return node;
	}

	@Override
	public boolean update(T oldData, T newData) {
		Node<T> node = find(root, oldData);
		if (node != null) {
			node.data = newData;
			return true;
		}
		return false;
	}

	@Override
	public boolean delete(T data) {
		if (root == null)
			return false;
		if (root.data.equals(data)) {
			root = null;
			return true;
		}
		return false;
	}

	@Override
	public boolean search(T data) {
		return find(root, data) != null;
	}

	private Node<T> find(Node<T> node, T data) {
		if (node == null)
			return null;
		if (node.data.equals(data))
			return node;

		Node<T> left = find(node.left, data);
		return (left != null) ? left : find(node.right, data);
	}

	public void inorder() {
		inorderTraversal(root);
		System.out.println();
	}

	private void inorderTraversal(Node<T> node) {
		if (node == null)
			return;

		inorderTraversal(node.left);
		System.out.print(node.data + " ");
		inorderTraversal(node.right);
	}

	public void preorder() {
		preorderTraversal(root);
		System.out.println();
	}

	private void preorderTraversal(Node<T> node) {
		if (node == null)
			return;

		System.out.print(node.data + " ");
		preorderTraversal(node.left);
		preorderTraversal(node.right);
	}

	public T findMin() {
		return findMinValue(root);
	}

	private T findMinValue(Node<T> node) {
		if (node == null)
			return null;

		T min = node.data;

		T left = findMinValue(node.left);
		T right = findMinValue(node.right);

		if (left != null && left.compareTo(min) < 0)
			min = left;

		if (right != null && right.compareTo(min) < 0)
			min = right;

		return min;
	}

	public T findMax() {
		return findMaxValue(root);
	}

	private T findMaxValue(Node<T> node) {
		if (node == null)
			return null;

		T max = node.data;

		T left = findMaxValue(node.left);
		T right = findMaxValue(node.right);

		if (left != null && left.compareTo(max) > 0)
			max = left;

		if (right != null && right.compareTo(max) > 0)
			max = right;

		return max;
	}

	public T successor(T data) {
		List<T> list = new ArrayList<>();
		collectPreorder(root, list);

		for (int i = 0; i < list.size() - 1; i++) {
			if (list.get(i).equals(data)) {
				return list.get(i + 1);
			}
		}
		return null;
	}

	private void collectPreorder(Node<T> node, List<T> list) {
		if (node == null)
			return;

		list.add(node.data);
		collectPreorder(node.left, list);
		collectPreorder(node.right, list);
	}

	@Override
	public String print() {
		StringBuilder sb = new StringBuilder("[");
		preorderPrint(root, sb);
		if (sb.length() > 1)
			sb.setLength(sb.length() - 2);
		sb.append("]");
		return sb.toString();
	}

	private void preorderPrint(Node<T> node, StringBuilder sb) {
		if (node == null)
			return;
		sb.append(node.data).append(", ");
		preorderPrint(node.left, sb);
		preorderPrint(node.right, sb);
	}
}
