import java.util.*;
public class Array_5 {
    public static void main(String[] args) {

        // remove duplicates from sorted array
//        int[] arr = {1,2,2,2,2,3,3,4,5};
        // Brute force approach
//        HashMap<Integer, Integer> map = new HashMap<>();
//        for (int k : arr) {
//            map.put(k, map.getOrDefault(k, 0)+1);
//        }
//
//        for (int key : map.keySet()) {
//            System.out.println(key);
//        }
//        System.out.println(map.size());

        // Optimized approach
//        int i = 0;
//        int j = 1;
//        while (j < arr.length) {
//            if (arr[j] == arr[i]) {
//                j++;
//            } else {
//                i++;
//                arr[i] = arr[j];
//                j++;
//            }
//        }
//        System.out.println(i+1);

        // find first repeating element
//        int[] arr = {10,5,3,4,5,3,6};
        // Brute force approach
//        for (int i=0; i < arr.length; i++) {
//            for (int j=i+1; j < arr.length; j++) {
//                if (arr[j] == arr[i]) {
//                    System.out.println(arr[i]);
//                    return;
//                }
//            }
//        }

        // Optimized approach
//        HashMap<Integer, Integer> map = new HashMap<>();
//        for (int k : arr) {
//            map.put(k, map.getOrDefault(k, 0)+1);
//        }
//        for (int a : arr) {
//            if (map.get(a) > 1) {
//                System.out.println(a);
//                return;
//            }
//        }

        // find index whose left & right sums are equal
//        int[] nums = {1,7,3,6,5,6};
        // Brute force approach
//        int k = 1;
//        while (k < nums.length-1) {
//            int sum1 = 0;
//            int sum2 = 0;
//            for (int i=0; i < k; i++) {
//                sum1 += nums[i];
//            }
//            for (int j=k+1; j < nums.length; j++) {
//                sum2 += nums[j];
//            }
//            if (sum1 == sum2) {
//                System.out.println(k);
//                return;
//            } else {
//                k++;
//            }
//        }

        // Optimized approach
//        int n = nums.length;
//        int[] leftSum = new int[n];
//        int[] rightSum = new int[n];
//
//        leftSum[0] = nums[0];
//        for (int i = 1; i < n; i++) {
//            leftSum[i] = leftSum[i-1] + nums[i];
//        }
//        rightSum[n-1] = nums[n-1];
//        for (int i = n-2; i >= 0; i--) {
//            rightSum[i] = rightSum[i+1] + nums[i];
//        }
//
//        for (int i=0; i < n; i++) {
//            if (leftSum[i] == rightSum[i]) {
//                System.out.println(i);
//                return;
//            }
//        }

        // find missing element from array of duplicates (1-n)
        int[] arr = {1,2,4,4,6,2};
        for (int i=0; i < arr.length; i++) {
            int value = Math.abs(arr[i]);
            int position = value - 1;
            if (arr[position] > 0) {
                arr[position] = -arr[position];
            }
        }
        for (int i=0; i < arr.length; i++) {
            if (arr[i] > 0) {
                System.out.println(i+1);
            }
        }
    }
}
