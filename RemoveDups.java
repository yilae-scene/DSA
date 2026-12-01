public class RemoveDups {
//    Given a sorted array nums, remove the duplicates
//    in-place such that each element appears only once and returns the new length.
//    Do not allocate extra space for another array; you must do this
//    by modifying the input array in-place with O(1) extra memory.
//
//    Example:
//
//    Input: nums = [1, 1, 2]
//    Output: 2

    public static void main(String[] args) {
        System.out.println(newLength( new int[]{1, 1 ,2, 2, -4,1, 4, 8, 1, 5}) );
    }

    public static int newLength(int [] arr){
        int newLen = 0;
        for(int i = 0; i < arr.length; i++){
            if(counter(arr, i)){
                newLen++;
            }
        }
        return newLen;
    }

    public static boolean counter(int [] arr, int i){
        for(int j = 0; j < i; j++){
            if(arr[j] == arr[i]){
                return false;
            }
        }
        return true;
    }
}
