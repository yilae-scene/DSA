public class searchANumber {
//    Write a program  to check
//        if an array contains a number in Java.
//
//    int[] intArray = {1,2,3,4,5,6};
//    searchInArray(intArray, 6); // 5
    public static void main(String[] args) {
        System.out.println(searchInArray(new int[]{1,2,3,4,5,6}, 6));
        System.out.println(searchInArrayBinary(new int[]{1,2,3,4,5,6}, 7));

    }

    public static int searchInArray(int [] arr, int valueToSearch) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == valueToSearch) {
                return i;
            }
        }
        return -1;
    }

    public static int searchInArrayBinary(int [] arr, int valueToSearch){
        int start = 0;
        int end = arr.length;

        while(start < end){
            int middle = (start + end) / 2;
            if(arr[middle] < valueToSearch){
                start = middle + 1;
            }
            if(arr[middle] > valueToSearch){
                end = middle - 1;
            }
            if(arr[middle] == valueToSearch){
                return middle;
            }
        }
        return -1;
    }
}
