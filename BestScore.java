import java.util.Arrays;

public class BestScore {
//    Given an array, write a function to get first, second best scores
//    from the array and return it in new array.
//
//    Array may contain duplicates.
//
//    Example
//
//            myArray = {84,85,86,87,85,90,85,83,23,45,84,1001,2,101}
//    firstSecond(myArray) // {90, 87}

    public static void main(String[] args) {
       int [] myArray = {84,85,86,87,85,90,852,83,23,45,84,1001,2,2580};
    System.out.println(Arrays.toString(twoBestScores(myArray)));
    }

    public static int[] twoBestScores(int [] arr){
        int bestScore = Integer.MIN_VALUE; //O(1)
        int secondBest = 0; //O(1)
        for(int i = 0; i < arr.length; i++) { //O(n)
            if (bestScore < arr[i]) {
                bestScore = arr[i]; //O(1)
            }
        }
        for(int i = 0; i < arr.length; i++){ //O(n)
                if(secondBest < arr[i] && arr[i] < bestScore){
                    secondBest = arr[i]; //O(1)
                }
        }
        return new int []{bestScore, secondBest}; // which is O(2n) => O(n)
    }
}
