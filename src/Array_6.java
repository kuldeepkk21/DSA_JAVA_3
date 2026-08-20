import java.util.*;
public class Array_6 {
    public static String getStart(HashMap<String, String> tickets) {
        for (String key : tickets.keySet()) {
            if (!tickets.containsValue(key)) {
                return key;
            }
        }
        return null;
    }
    public static void main(String[] args) {
        // source to destination trip
        HashMap<String, String> tickets = new HashMap<>();
        tickets.put("Chennai", "Bengaluru");
        tickets.put("Mumbai", "Delhi");
        tickets.put("Goa", "Chennai");
        tickets.put("Delhi", "Goa");

        String start = getStart(tickets);
        while (tickets.containsKey(start)) {
            System.out.println(start);
            start = tickets.get(start);
        }
        System.out.println(start);

        //  subarray sum equals to k
//        int[] arr = {10,2,-2,-20,10};
//        int k = -10;
//        HashMap<Integer, Integer> map = new HashMap<>();
//        map.put(0,1);
//        int ans = 0;
//        int sum = 0;
//        for (int j=0; j < arr.length; j++) {
//            sum += arr[j];
//            if (map.containsKey(sum-k)) {
//                ans += map.get(sum-k);
//            }
//            if (map.containsKey(sum)) {
//                map.put(sum, map.get(sum)+1);
//            } else {
//                map.put(sum, 1);
//            }
//        }
//        System.out.println(ans);

        // max subarray sum - Kadane's algo.
        int[] nums = {-2,1,-3,4,-1,2,1,-5,4};
        int sum = 0;
        int max = Integer.MIN_VALUE;
        for (int i=0; i < nums.length; i++) {
            sum += nums[i];
            max = Math.max(max, sum);
            if (sum < 0) {
                sum = 0;
            }
        }
        System.out.println(max);


    }
}
