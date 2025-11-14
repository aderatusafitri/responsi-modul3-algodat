public class Main {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        for (int i = 0; i < 100; i++) {
            int value = (i * 37 + 11) % 100 + 1;
            list.add(value);
        }

        System.out.println("Linked List sebelum sorting:");
        list.display();

        // bubble sort
        LinkedList listBubble = list.cloneList();
        long startBubble = System.nanoTime();
        listBubble.bubbleSort();
        long endBubble = System.nanoTime();
        double waktuBubble = (endBubble - startBubble) / 1_000_000_000.0;
        System.out.printf("\nWaktu eksekusi Bubble Sort: %.9f detik\n", waktuBubble);

        // selection sort
        LinkedList listSelection = list.cloneList();
        long startSelection = System.nanoTime();
        listSelection.selectionSort();
        long endSelection = System.nanoTime();
        double waktuSelection = (endSelection - startSelection) / 1_000_000_000.0;
        System.out.printf("Waktu eksekusi Selection Sort: %.9f detik\n", waktuSelection);

        System.out.println("\nLinked List setelah sorting:");
        listSelection.display();

        int target = 50;

        // linear search
        long startLinear = System.nanoTime();
        int indexLinear = listSelection.linearSearch(target);
        long endLinear = System.nanoTime();
        double waktuLinear = (endLinear - startLinear) / 1_000_000_000.0;
        System.out.printf("\nWaktu eksekusi Linear Search: %.9f detik\n", waktuLinear);
        if (indexLinear != -1)
            System.out.println("Linear Search -> Target: " + target + " ada di indeks: " + indexLinear);
        else
            System.out.println("Linear Search -> Target tidak ditemukan.");

        long startBinary = System.nanoTime();
        int indexBinary = listSelection.binarySearch(target);
        long endBinary = System.nanoTime();
        double waktuBinary = (endBinary - startBinary) / 1_000_000_000.0;
        System.out.printf("\nWaktu eksekusi Binary Search: %.9f detik\n", waktuBinary);
        if (indexBinary != -1)
            System.out.println("Binary Search -> Target: " + target + " ada di indeks: " + indexBinary);
        else
            System.out.println("Binary Search -> Target tidak ditemukan.");
    }
}