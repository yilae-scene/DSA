import java.util.Arrays;

public class TwoSums {
//    Given an array of integers nums and an integer
//    target, return indices of the two numbers such that they add up to target.
//    You may assume that each input would have exactly one solution,
//    and you may not use the same element twice.
//
//            Examples
//
//    Input: nums = [2,7,11,15], target = 9
//    Output: [0,1]
//    Output: Because nums[0] + nums[1] == 9, we return [0, 1]
//
//
//    Input: nums = [3,2,4], target = 6
//    Output: [1,2]

    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSums(new int[] {3,2,4},
                7)));
    }
    public static int [] twoSums (int [] arr, int target){
        for(int i = 0; i < arr.length - 1; i++){
            for(int j = i + 1; j < arr.length; j++){
                if(arr[i] + arr[j] == target){
                    return new int [] {i, j};
                }
            }
        }
        return new int []{-1, -1};
    }
}
