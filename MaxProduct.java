public class MaxProduct {
//    How to find maximum product of
//    two integers in the array where
//    all elements are positive.
//    Example
//
//    int[] intArray = {10,20,30,40,50};
//    maxProduct(intArray) // (40,50);

    public static void main(String[] args) {
        System.out.println(maxProduct(new int[]{100,5,120,30,15,40,520}));
    }

    public static String maxProduct(int [] arr){
        int firstNumber = Integer.MIN_VALUE;
        int secondNumber = Integer.MIN_VALUE;

        for (int j : arr) {
            if (firstNumber < j) {
                firstNumber = j;
            }
        }
        for (int j : arr) {
            if (secondNumber < j && j < firstNumber) {
                secondNumber = j;
            }
        }
        System.out.println("Product will be "+firstNumber*secondNumber);
        return secondNumber+" "+firstNumber;

//        for(int i : arr) {
//            if (i > firstNumber ) {
//                secondNumber = firstNumber;
//                firstNumber = i;
//                //second = first;
//            }else if( i > secondNumber){
//                secondNumber = i;
//            }
//
//        }
//        String answer = "";
//        answer = firstNumber + "," + secondNumber;
//        return answer;
    }
}
