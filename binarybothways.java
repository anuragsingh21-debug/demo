package searching;
public class binarybothways {
    public static void main(String[] args) {
        // int[] arr = { 11, 22, 33, 44, 55, 66};
        int[] arr = { 88, 77, 66, 55, 44, 33, 22, 11 };
        int target = 55;
        int answer = searxh(arr, target);
        System.out.println(answer);

    }

    static int searxh(int[] arr, int target) {

        int left = 0;
        int right = arr.length - 1;

        boolean acs;
        if (arr[left] < arr[right]) {
            acs = true;
        } else {
            acs = false;
        }

        if (acs) {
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

        else {
            while (right >= left) {
                int middle = (left + right) / 2;

                if (arr[middle] == target) {
                    return middle;
                } else if (arr[middle] > target) {
                    left = middle + 1;
                } else if (arr[middle] < target) {
                    right = middle - 1;
                }

            }
            return -1;
        }

    }

}

// public class binarybothways {
// public static void main(String[] args) {
// // int[] arr = { 11, 22, 33, 44, 55, 66};
// int[] arr = { 99, 88, 77, 66, 55, 44, 33, 22, 11 };
// int target = 55;
// int answer = searxh(arr, target);
// System.out.println(answer);

// }

// static int searxh(int[] arr, int target) {

// int left = 0;
// int right = arr.length - 1;

// boolean acs;
// if (arr[left] < arr[right]) {
// acs = true;
// } else {
// acs = false;
// }

// while (left <= right) {
// int middle = (left + right) / 2;

// if (arr[middle] == target) {
// return middle;
// }

// if (acs) {
// }
// if (arr[middle] < target) {
// left = middle + 1;
// } else if (arr[middle] > target) {
// right = middle - 1;
// }

// else {
// if (arr[middle] > target) {
// left = middle + 1;
// } else if (arr[middle] < target) {
// right = middle - 1;
// }

// }
// }
// return -1;

// }

// }