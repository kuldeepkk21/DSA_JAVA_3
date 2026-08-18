public class Array_3 {
    public static void main(String[] args) {

//         sort an array of 0s & 1s
//        int[] arr = {0,1,0,1,0,1,1,1,0,1};
//         Brute Force Approach
//        int[] arr2 = new int[arr.length];
//        int k = 0;
//        for (int i=0; i < arr.length; i++) {
//            if (arr[i] == 0) {
//                arr2[k] = arr[i];
//                k++;
//            }
//        }
//        for (int i=0; i < arr.length; i++) {
//            if (arr[i] == 1) {
//                arr2[k] = arr[i];
//                k++;
//            }
//        }
//        for (int s : arr2) {
//            System.out.print(s+" ");
//        }

//         Optimised Approach by 2 pointers
//        int i = 0;
//        int j = arr.length-1;
//        while (i < j) {
//            if (arr[i] == 1 && arr[j] == 0) {
//                arr[i] = 0;
//                arr[j] = 1;
//            }
//            if (arr[i] == 0) {
//                i++;
//            }
//            if (arr[j] == 1) {
//                j--;
//            }
//        }

        // find missing no. in an array from range 0-n
//        int[] nums = {5,0,4,3,1};
//         Brute Force Approach
//        int sum1 = 0;
//        int sum2 = 0;
//        int n = 5;
//        for (int i=0; i <= n; i++) {
//            sum1 += i;
//        }
//        for (int i=0; i < nums.length; i++) {
//            sum2 += nums[i];
//        }
//        int number = sum1 - sum2;
//        System.out.println(number);

//         Optimized Approach by XOR
//        int xorSum = 0;
//        for (int k : nums) {
//            xorSum = xorSum ^ k;
//        }
//        int k = nums.length;
//        for (int i=0; i <= k; i++) {
//            xorSum = xorSum ^ i;
//        }
//        System.out.println(xorSum);

        // find unique element in an array
//        int[] numbers = {2,1,3,2,3,4,1};
//        int xor = 0;
//        for (int n : numbers) {
//            xor = xor ^ n;
//        }
//        System.out.println(xor);

        // sort an array of 0s, 1s & 2s
        int[] arr = {1,0,1,2,1,0,1,2,0};

        // Brute Force Approach
//        int count0 = 0;
//        int count1 = 0;
//        int count2 = 0;
//        for (int i=0; i < arr.length; i++) {
//            if (arr[i] == 0) {
//                count0++;
//            } else if (arr[i] == 1) {
//                count1++;
//            } else {
//                count2++;
//            }
//        }
//
//        int idx = 0;
//        for (int i=0; i < count0; i++) {
//            arr[idx++] = 0;
//        }
//        for (int i=0; i < count1; i++) {
//            arr[idx++] = 1;
//        }
//        for (int i=0; i < count2; i++) {
//            arr[idx++] = 2;
//        }
//
//        for (int h : arr) {
//            System.out.print(h+" ");
//        }

        // Optimized Approach by 3 pointers
        int mid = 0;
        int low = 0;
        int high = arr.length-1;

        while (mid <= high) {
            if (arr[mid] == 0) {
                int temp = arr[low];
                arr[low] = arr[mid];
                arr[mid] = temp;
                low++;
                mid++;
            } else if (arr[mid] == 1) {
                mid++;
            } else {
                int temp = arr[high];
                arr[high] = arr[mid];
                arr[mid] = temp;
                high--;
            }
        }

        for (int k : arr) {
            System.out.print(k+" ");
        }
    }
}
