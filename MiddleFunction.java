import java.util.Arrays;

public class MiddleFunction {
   /* Write a function called middle that takes an array and returns a new
   array
    that contains all but the first and last elements.
    myArray = [1, 2, 3, 4]
    middle(myArray)  # [2,3].*/

    public static void main(String[] args) {
        int [] myArray = {1, 2, 3, 4,5,8,9,3,4,7,8,1,2,5,4,7};
        System.out.println(Arrays.toString(middleFunction(myArray)));
    }

    public static int [] middleFunction(int [] arr){
        int [] newArr = new int [arr.length - 2];  //O(1)
        for(int i = 1; i < arr.length - 1; i++){  //O(n - 2)
                newArr[i - 1] = arr[i];     //O(1)
        }
        return newArr;
    }  // over all it have a time complexity of o(n)
}
