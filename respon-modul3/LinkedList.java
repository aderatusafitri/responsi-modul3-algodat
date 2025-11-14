public class LinkedList {
    Node head;

    public void add(int angka) {
        Node baru = new Node(angka);
        if (head == null) {
            head = baru;
            return;
        }
        Node temp = head;
        while (temp.next != null)
            temp = temp.next;
        temp.next = baru;
    }

    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.angka);
            if (temp.next != null) System.out.print(" -> ");
            temp = temp.next;
        }
        System.out.println();
    }

    public int size() {
        int count = 0;
        Node temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    public Node getNode(int posisi) {
        Node temp = head;
        for (int i = 0; i < posisi && temp != null; i++) {
            temp = temp.next;
        }
        return temp;
    }

    // bubble sort (ascending)
    public void bubbleSort() {
        if (head == null) return;
        boolean swap;
        Node current;
        Node endList = null;
        do {
            swap = false;
            current = head;
            while (current.next != endList) {
                if (current.angka > current.next.angka) {
                    int temp = current.angka;
                    current.angka = current.next.angka;
                    current.next.angka = temp;
                    swap = true;
                }
                current = current.next;
            }
            endList = current;
        } while (swap);
    }

    // selection sort (ascending)
    public void selectionSort() {
        for (Node i = head; i != null; i = i.next) {
            Node min = i;
            for (Node j = i.next; j != null; j = j.next) {
                if (j.angka < min.angka)
                    min = j;
            }
            int temp = i.angka;
            i.angka = min.angka;
            min.angka = temp;
        }
    }

    // linear search
    public int linearSearch(int target) {
        Node temp = head;
        int index = 0;
        while (temp != null) {
            if (temp.angka == target)
                return index;
            index++;
            temp = temp.next;
        }
        return -1;
    }

    // binary search
    int binarySearch(int target) {
        int left = 0;
        int right = size() - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            Node midNode = getNode(mid);
            if (midNode == null) return -1;
            if (midNode.angka == target) return mid;
            else if (midNode.angka < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    LinkedList cloneList() {
        LinkedList newList = new LinkedList();
        Node temp = head;
        while (temp != null) {
            newList.add(temp.angka);
            temp = temp.next;
        }
        return newList;
    }
}