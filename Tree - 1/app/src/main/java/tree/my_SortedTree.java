package tree;

public class my_SortedTree {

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
 
        // Bubble sort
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
 
    // make_Tree() — kosong, belum diimplementasi di versi 1
    public void make_Tree() {
 
    }
 
    // Traversal() — kosong, belum diimplementasi di versi 1
    public void traversal() {
        
    }
}