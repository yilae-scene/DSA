public class IsUnique {
//    Write a program to check if an
//    array is unique or not.
//    Example
//
//    int[] intArray = {1,2,3,4,5,6};
//    isUnique(intArray) // true

    public static void main(String[] args) {
        System.out.println(isItReallyUnique(new int[]{16,11,2,23,43,11, 55,
                69}));
    }

    public static boolean isItReallyUnique(int [] arr){
        for(int i = 0; i < arr.length - 1; i++){
            for(int j = i + 1; j < arr.length; j++){
                if(arr[i] == arr[j]){
                    return false;
                }
            }
        }

        return true;
    }
}
