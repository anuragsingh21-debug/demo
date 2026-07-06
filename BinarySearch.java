package searching;
// 1M elememts ke array me linear search me 1M comparison hoga and binary me only approx 20 worst case me

public class BinarySearch {

    public static void main(String[] args) {

        int[] arr = { 11, 22, 33, 44, 55, 66 };
        int target = 220;
        int answer = searxh(arr, target);
        System.out.println(answer);

    }

    static int searxh(int[] arr, int target) {

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int middle = (left + right) / 2;

            if (arr[middle] == target) {
                return middle;
            } else if (arr[middle] < target) {
                left = middle + 1;
            } else if (arr[middle] > target) {
                right = middle - 1;
            }

        }
        return -1;
    }
}
