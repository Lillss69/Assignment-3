package Module7;

public class SearchComparison {

        public static void main(String[] args) {

            int[] arr = {10, 20, 30, 40, 50, 60};
            int key = 40;

            // Linear Search
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] == key) {
                    System.out.println("Linear Search: Element found at index " + i);
                    break;
                }
            }

            // Binary Search
            int low = 0;
            int high = arr.length - 1;

            while (low <= high) {
                int mid = (low + high) / 2;

                if (arr[mid] == key) {
                    System.out.println("Binary Search: Element found at index " + mid);
                    break;
                }
                else if (arr[mid] < key) {
                    low = mid + 1;
                }
                else {
                    high = mid - 1;
                }
            }
        }
    }

