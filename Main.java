import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        String[] strings = {"lskjdf", "sdkfjdsk", "skdjfksd"};
//        int [] ints = new int [3];
//        ints[0]= 1;
//        ints[1]= 2;
//        ints[2]= 3;
//        System.out.println(Arrays.toString(strings));
//        System.out.println(Arrays.toString(ints));
//
//        TwoDimensionalArray twoDim = new TwoDimensionalArray(10 , 3);
//
//        System.out.println(Arrays.deepToString(twoDim.arr));
//        twoDim.traverse();
//        System.out.println(twoDim.searchValue(13));
//        twoDim.traverse();
        findAverageTemp();
    }

    public static void findAverageTemp(){
        System.out.println("How many day do you want to get temp for?");
        Scanner scan = new Scanner(System.in);
        int rows = Integer.parseInt(scan.nextLine());
        System.out.println("How many times of temp per day?");
        int cols = Integer.parseInt(scan.nextLine());
        int[][] arr = new int[rows][cols];
           for(int row = 0; row < rows; row++){
               for(int col = 0; col < cols; col++ ){
                   System.out.println("Input temp");
                   arr[row][col] = Integer.parseInt(scan.nextLine());
               }
           }
        System.out.println(findAvarage(arr));
    }

    public static String findAvarage(int [][] arr){
        int total = 0;
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[i].length; j++){
                total += arr[i][j];
            }
        }
        return "TOTAL.TEMP: "+total+"C degree and AVE.TEMP is "+ (total / (double)arr.length)+"C degree";
    }

}
