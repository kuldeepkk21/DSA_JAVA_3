public class Array_7 {
    public static void main(String[] args) {
        int[][] arr = {{1,2,3},{4,5,6},{7,8,9}};
        int row = arr.length;
        int col = arr[0].length;

//        int[] result = new int[arr.length];
//        int k = 0;
//        for (int i=0; i < col; i++) {
//            int sum = 0;
//            for (int j=0; j < row; j++) {
//                sum += arr[j][i];
//            }
//            result[k++] = sum;
//        }
//        for (int r : result) {
//            System.out.print(r+" ");
//        }

        // wave pattern printing
        for (int i = 0; i < col; i++) {
            if (i % 2 == 0) {
                for (int j=0; j < row; j++) {
                    System.out.println(arr[j][i]);
                }
            } else {
                for (int j=row-1; j >= 0; j--) {
                    System.out.println(arr[j][i]);
                }
            }
        }

        // transpose of matrix
        int[][] newarr = new int[col][row];
        for (int i=0; i < row; i++) {
            for (int j=0; j < col; j++) {
                newarr[j][i] = arr[i][j];
            }
        }
        for (int i=0; i < newarr.length; i++) {
            for (int j=0; j < newarr[0].length; j++) {
                System.out.print(newarr[i][j]+" ");
            }
            System.out.println( );
        }

        // rotate matrix by 90 degree
        for (int i=0; i < row; i++) {
            for (int j=i+1; j < col; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
        for (int i=0; i < row; i++) {
            int j = 0;
            int k = col-1;
            while (j < k) {
                int temp = arr[i][j];
                arr[i][j] = arr[i][k];
                arr[i][k] = temp;
                j++;
                k--;
            }
        }
        for (int i=0; i < arr.length; i++) {
            for (int j=0; j < arr[0].length; j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println( );
        }


        // spiral print of matrix
        int startingRow = 0;
        int endingRow = row-1;
        int startingColumn = 0;
        int endingColumn = col-1;
        while (startingRow <= endingRow && startingColumn <= endingColumn) {
            for (int i=startingColumn; i <= endingColumn; i++) {
                System.out.print(arr[startingRow][i]+" ");
            }
            startingRow++;
            for (int i=startingRow; i <= endingRow; i++) {
                System.out.print(arr[i][endingColumn]+" ");
            }
            endingColumn--;
            if (startingRow <= endingRow) {
                for (int i=endingColumn; i >= startingColumn; i--) {
                    System.out.print(arr[endingRow][i]+" ");
                }
                endingRow--;
            }
            if (startingColumn <= endingColumn) {
                for (int i=endingRow; i >= startingRow; i--) {
                    System.out.print(arr[i][startingColumn]+" ");
                }
                startingColumn++;
            }
        }
    }
}
