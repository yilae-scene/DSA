import java.util.Arrays;

public class DuplicateNumber {
//    Write a function which takes integer array as
//    a parameter and returns a new integer array with unique elements.
//        (remove duplicates)
//
//    Example
//
//    removeDuplicates({1, 1, 2, 2, 3, 4, 5})
//    Output : [1, 2, 3, 4, 5]

    public static void main(String[] args) {
            int [] dupes = {4, 2, 4, 7, 2, 9};
        System.out.println(Arrays.toString(removeDupes(dupes)));
    }
    public static int [] removeDupes(int [] nums){
        int len = 0;
        for(int i  = 0; i < nums.length; i++){
            if(checkForDupes(nums, i)){
                len++;
            }
        }

        int [] newArray = new int[len];
        int index = 0;
        for(int i = 0; i < nums.length; i++){
            if(checkForDupes(nums, i)){
                newArray[index] = nums[i];
                index++;
            }
        }
        return newArray;
    }

    public static boolean checkForDupes(int [] arr, int i){
        for(int j = 0; j < i; j++){
            if(arr[j] == arr[i]){
                return false;
            }
        }
        return true;
    }
}
