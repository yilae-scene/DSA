import java.util.Arrays;

public class RotateMatrix {
//    Given an image represented by an
//    NxN matrix write a method to rotate the image by 90 degrees.
//    You have to rotate the image in-place,
//    which means you have to modify the input 2D matrix directly.
//    DO NOT allocate another 2D matrix and do the rotation.

    public static void main(String[] args) {
       rotateMatrix(new int[][]{{1,2,3},{4,5,6,},{7,8,9}});
    }

    public static void rotateMatrix(int [][] arr) {
        if(arr.length == 0 || arr.length != arr[0].length) return;
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
//        for (int i = 0; i < n; i++) {
//            int left = 0;
//            int right = n - 1;
//            while (left < right) {
//                int temp = arr[i][left];
//                arr[i][left] = arr[i][right];
//                arr[i][right] = temp;
//                left++;
//                right--;
//            }
        //}
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n -2; j++){
                int temp = arr[i][j];
                arr[i][j]= arr[i][n -1-j];
                 arr[i][n -1-j]=temp;

            }
        }
        System.out.println(Arrays.deepToString(arr));
    }
}
