package Module9;

public class Subsets {


        static void findSubsets(int[] arr, int index, String current) {

            if (index == arr.length) {
                System.out.println(current);
                return;
            }

            findSubsets(arr, index + 1, current + arr[index] + " ");
            findSubsets(arr, index + 1, current);
        }

        public static void main(String[] args) {

            int[] arr = {1, 2, 3};

            findSubsets(arr, 0, "");
        }
    }

