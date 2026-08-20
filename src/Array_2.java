import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

public class Array_2 {
    public static void main(String[] args) {

        // reverse an array
//        int[] arr = {1,2,3,4,5};
//        int i = 0;
//        int j = arr.length-1;
//        while (i < j) {
//            int temp = arr[i];
//            arr[i] = arr[j];
//            arr[j] = temp;
//            i++;
//            j--;
//        }
//        for (int k : arr) {
//            System.out.print(k+" ");
//        }

        // shift elements by 1 position in array
//        int[] arr = {1,2,3,4,5,6};
//        int temp = arr[arr.length-1];
//        for (int i = arr.length-1; i > 0; i--) {
//            arr[i] = arr[i-1];
//        }
//        arr[0] = temp;
//
//        for (int k : arr) {
//            System.out.print(k+" ");
//        }


        // shift array elements by k position
//        int[] arr = {1,2,3,4,5,6};
//        int size = 4;
//        int k = size;
//        int[] temp = new int[size];
//
//        for (int j=0; j < size; j++) {
//            temp[j] = arr[arr.length-k];
//            k--;
//        }
//
//        for (int i = arr.length-1; i >= 0; i--) {
//            if (i <= size-1) {
//                arr[i] = temp[i];
//            }
//            else {
//                arr[i] = arr[i-size];
//            }
//        }
//
//        for (int el : arr) {
//            System.out.print(el+" ");
//        }

        int[] arr1 = {1,2,3,4,5};
        int[] arr2 = {2,5,7,8,1,5};

        // Union of 2 arrays
        HashSet<Integer> set = new HashSet<>();
        for (int i=0; i < arr1.length; i++) {
            set.add(arr1[i]);
        }
        for (int j=0; j < arr2.length; j++) {
            set.add(arr2[j]);
        }
        System.out.println(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            System.out.print(it.next()+" ");
        }
        System.out.println();

        // intersection of 2 arrays
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i=0; i < arr1.length; i++) {
            map.put(arr1[i], map.getOrDefault(arr1[i], 0)+1);
        }
        for (int j=0; j < arr2.length; j++) {
            map.put(arr2[j], map.getOrDefault(arr2[j], 0)+1);
        }
        for (int k : map.keySet()) {
            if (map.get(k) > 1) {
                System.out.print(k+" ");
            }
        }

        // highest & lowest freq. elements in array
//        int[] arr = {1,1,2,2,2,3,3,3,3,4,5,5};
//        HashMap<Integer, Integer> freq = new HashMap<>();
//
//        for (int num : arr) {
//            freq.put(num, freq.getOrDefault(num, 0) + 1);
//        }
//        for (int i : freq.keySet()) {
//            System.out.println(i + " -> " + freq.get(i));
//        }
//
//        int maxFreq = -1;
//        int maxFreqKey = -1;
//        for (int key : freq.keySet()) {
//            if (freq.get(key) > maxFreq) {
//                maxFreq = freq.get(key);
//                maxFreqKey = key;
//            }
//        }
//        System.out.println(maxFreqKey);
//
//        int minFreq = Integer.MAX_VALUE;
//        int minFreqKey = -1;
//        for (int key : freq.keySet()) {
//            if (freq.get(key) < minFreq) {
//                minFreq = freq.get(key);
//                minFreqKey = key;
//            }
//        }
//        System.out.println(minFreqKey);

    }
}
