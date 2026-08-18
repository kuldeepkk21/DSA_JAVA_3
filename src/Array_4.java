import java.util.*;
public class Array_4 {
    public static void main(String[] args) {

        // 2 Sum - Brute force approach
//        int[] arr = {-1,-2,-3,-4,-5};
//        int target = -8;
//
//        for (int i=0; i < arr.length; i++) {
//            for (int j=i+1; j < arr.length; j++) {
//                if (arr[i] + arr[j] == target) {
//                    System.out.println("found");
//                    System.out.println(i);
//                    System.out.println(j);
//                }
//            }
//        }

        // 2 sum for a sorted array
//        int[] arr2 = {1,2,3,4,5};
//        int target2 = 7;
//        int i = 0;
//        int j = arr2.length-1;
//        while (i < j) {
//            if (arr2[i] + arr2[j] == target2) {
//                System.out.println("found");
//                System.out.println(i);
//                System.out.println(j);
//                break;
//            } else if (arr2[i] + arr2[j] > target2) {
//                j--;
//            } else {
//                i++;
//            }
//        }

        // Optimized approach using hashmap
//        int[] arr = {5,2,11,7,15};
//        int target = 9;
//        HashMap<Integer, Integer> map = new HashMap<>();
//        for (int i=0; i < arr.length; i++) {
//            int first = arr[i];
//            int second = target - first;
//            if (map.containsKey(second)) {
//                System.out.println(i);
//                System.out.println(map.get(second));
//                return;
//            } else {
//                map.put(first, i);
//            }
//        }


        // 3 sum - Brute force approach
//        int[] arr3 = {-1,0,1,2,-1,-4};
//        Set<List<Integer>> result = new HashSet<>();
//
//        for (int i = 0; i < arr3.length-2 ; i++) {
//            for (int j = i+1; j < arr3.length-1; j++) {
//                for (int k = j+1; k < arr3.length; k++) {
//                    if (arr3[i] + arr3[j] + arr3[k] == 0) {
//                        List<Integer> temp = new ArrayList<>();
//                        temp.add(arr3[i]);
//                        temp.add(arr3[j]);
//                        temp.add(arr3[k]);
//                        Collections.sort(temp);
//                        result.add(temp);
//                    }
//                }
//            }
//        }
//        System.out.println(result);


        // optimized approach using hashmap
//        int[] arr = {-1,0,1,2,2,-1,-4};
//        Set<List<Integer>> result = new HashSet<>();
//
//        for (int i=0; i < arr.length; i++) {
//            HashMap<Integer, Integer> map = new HashMap<>();
//            int target = -arr[i];
//            for (int j = i+1; j < arr.length; j++) {
//                int b = arr[j];
//                int c = target - b;
//                if (map.containsKey(c)) {
//                    List<Integer> temp = new ArrayList<>();
//                    temp.add(arr[i]);
//                    temp.add(arr[j]);
//                    temp.add(c);
//                    Collections.sort(temp);
//                    result.add(temp);
//                } else {
//                    map.put(b, j);
//                }
//            }
//        }
//        System.out.println(result);

        // optimized approach using 2 pointers & sorted
//        int[] arr = {-1,0,1,2,2,-1,-4};
//        Arrays.sort(arr);
//
//        for (int i=0; i < arr.length-2; i++) {
//            // skip duplicate first elements
//            if (i > 0 && arr[i] == arr[i-1]) {
//                continue;
//            }
//            int j = i+1;
//            int k = arr.length-1;
//            while (j < k) {
//                if (arr[i] + arr[j] + arr[k] == 0) {
//                    System.out.print(arr[i]+" ");
//                    System.out.print(arr[j]+" ");
//                    System.out.println(arr[k]);
//                    j++;
//                    k--;
//                    // skip duplicates
//                    while (j < k && arr[j] == arr[j-1]) {
//                        j++;
//                    }
//                } else if (arr[i] + arr[j] + arr[k] > 0) {
//                    k--;
//                } else {
//                    j++;
//                }
//            }
//        }

        // 4 sum
        int[] arr = {-2,-1,-1,1,1,2,2};
        for (int i=0; i < arr.length; i++) {
            if (i > 0 && arr[i] == arr[i-1]) {
                continue;
            }
            for (int j = i+1; j < arr.length;) {
                int p = j+1;
                int q = arr.length-1;
                while (p < q) {
                    int sum = arr[i] + arr[j] + arr[p] + arr[q];
                    if (sum > 0) {
                        q--;
                    } else if (sum < 0) {
                        p++;
                    } else {
                        System.out.println(arr[i] + " " + arr[j] + " " + arr[p] + " " + arr[q]);
                        p++;
                        q--;
                        while (p < q && arr[p] == arr[p-1]) {
                            p++;
                        }
                    }
                }
                j++;
                while (j < arr.length && arr[j] == arr[j-1]) {
                    j++;
                }
            }
        }

    }
}
