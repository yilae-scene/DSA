public class TWO_D_Arrays {
//    Given 2D array calculate the sum of diagonal elements.
//
//            Example
//
//            myArray2D= {{1,2,3},{4,5,6},{7,8,9}};
//              {1,2,3}
    //          {4,5,6}
    //          {7,8,9}
//    sumDiagonalElements(myArray2D) # 15

    public static void main(String[] args) {
        int [][] myArray2D= {{1,2,3},{4,5,6},{7,8,9}, {1,2,2,4}};
        System.out.println(sumOfDiagonalElements(myArray2D));
    }

    public static int sumOfDiagonalElements(int [] [] arr){
        //so the diagonal is when on first array it is [0, 0]
        //second array is [1, 1]
        // third array is [2,2]
        int sum = 0; // O(1)
        for(int i = 0; i < arr.length; i++){ // O(n)
            for(int j = 0; j < arr[i].length; j++){  // O(m)
                if(i == j){
                    sum += arr[i][j]; //O(1)
                }
            }
        }
        return sum;  //over all O(mn)
    }
}
