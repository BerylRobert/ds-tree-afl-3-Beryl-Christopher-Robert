package tree;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
 
        System.out.print("Masukkan jumlah angka: ");
        int count = scanner.nextInt();
        int[] inputNumbers = new int[count];
 
        System.out.print("Masukkan angka-angkanya: ");
        for (int i = 0; i < count; i++) {
            inputNumbers[i] = scanner.nextInt();
        }

        my_SortedTree sortedTree = new my_SortedTree(inputNumbers);

        sortedTree.sort();
 
        sortedTree.make_Tree();
 
        System.out.print("\nApakah kamu mau print tree-nya? (y/n): ");
        String answer = scanner.next();
 
        if (answer.equalsIgnoreCase("n")) {

            System.out.println("Program berhenti.");
        } else {
            sortedTree.traversal();
        }
 
        scanner.close();
    }
}
