package tree;

import java.util.LinkedList;
import java.util.Queue;
 
public class my_SortedTree {
 
    int[] numbers;
    my_Tree root;
 
    public my_SortedTree(int[] inputNumbers) {
        this.numbers = inputNumbers;
        this.root = null;
    }
 
    public void sort() {
        int n = numbers.length;
        boolean isValid = false;
        int check = 1;
        for (int i = 1; i <= 20; i++) {
            check = check * 2;
            if (check - 1 == n) {
                isValid = true;
                break;
            }
        }
        
        if (!isValid) {
            throw new RuntimeException("Jumlah input tidak valid! Harus 2^n - 1. Program berhenti.");
        }

        for (int i = 0; i < numbers.length - 1; i++) {
            for (int j = 0; j < numbers.length - 1 - i; j++) {
                if (numbers[j] > numbers[j + 1]) {
                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                }
            }
        }
 
        System.out.print("Sorted: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public void make_Tree() {
        root = buildTree(0, numbers.length - 1);
        System.out.println("Tree berhasil dibuat.");
    }

    private my_Tree buildTree(int start, int end) {

        if (start > end) return null;
 
        int mid = (start + end) / 2;
        my_Tree node = new my_Tree(numbers[mid]);

        node.childLeft  = buildTree(start, mid - 1);
        node.childRight = buildTree(mid + 1, end);
 
        return node;
    }

    public void traversal() {
        System.out.println("\n--- Traversal ---");
 
        System.out.print("BFS (Level Order) : ");
        bfs(root);
        System.out.println();
 
        System.out.print("Inorder            : ");
        inorder(root);
        System.out.println();
 
        System.out.print("Preorder           : ");
        preorder(root);
        System.out.println();
 
        System.out.print("Postorder          : ");
        postorder(root);
        System.out.println();
    }
 
    // BFS / Level Order
    private void bfs(my_Tree root) {
        if (root == null) return;
        Queue<my_Tree> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            my_Tree current = queue.poll();
            System.out.print(current.node + " ");
            if (current.childLeft != null)  queue.add(current.childLeft);
            if (current.childRight != null) queue.add(current.childRight);
        }
    }
 
    // Inorder: left → root → right
    private void inorder(my_Tree node) {
        if (node == null) return;
        inorder(node.childLeft);
        System.out.print(node.node + " ");
        inorder(node.childRight);
    }
 
    // Preorder: root → left → right
    private void preorder(my_Tree node) {
        if (node == null) return;
        System.out.print(node.node + " ");
        preorder(node.childLeft);
        preorder(node.childRight);
    }
 
    // Postorder: left → right → root
    private void postorder(my_Tree node) {
        if (node == null) return;
        postorder(node.childLeft);
        postorder(node.childRight);
        System.out.print(node.node + " ");
    }
}