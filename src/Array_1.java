public class Array_1 {
    public static void main(String[] args) {
//         swap alternate elements
//        int[] arr = {1,2,3,4,5,6};
//        for (int i = 0; i < arr.length; i++) {
//            if (i%2 == 1) {
//                int temp = arr[i];
//                arr[i] = arr[i-1];
//                arr[i-1] = temp;
//            }
//        }
//        for (int i : arr) {
//            System.out.print(i+" ");
//        }

        // common array elements
//        int[] arr1 = {1,2,3,4};
//        int[] arr2 = {2,8,1,3};
//
//        for (int i=0; i < arr2.length; i++) {
//            for (int j=0; j < arr1.length; j++) {
//                if (arr2[i] == arr1[j]) {
//                    System.out.println(arr2[i]);
//                }
//            }
//        }

        // alternate extreme elements
        int[] arr = {1,2,3,4,5,6};
        int i = 0;
        int j = arr.length-1;
        while (i <= j) {
            if (i==j) {
                System.out.print(arr[i]);
                break;
            }
            System.out.print(arr[i] + " ");
            System.out.print(arr[j] + " ");
            i++;
            j--;
        }

    }
}
