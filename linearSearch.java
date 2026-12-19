import java.util.*;

class LinearSearch {
    public static void main(String args[]) {

        int num = 10;
        int data[] = { 10, 20, 30 };

        for (int i = 0; i < data.length; i++) {
            if (data[i] == num) {
                System.out.println("Element found at index: " + i);
                return;
            }
        }

    }
}