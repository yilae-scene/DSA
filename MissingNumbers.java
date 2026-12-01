public class MissingNumbers {
//    Write Java function called findMissingNumberInArray
//    that takes an integer array containing n-1 unique elements
//    from a range of 1 to n, with one missing number, and returns the missing number.
//            Example
//            myArray = {1,2,3,4,6}
//    findMissingNumberInArray(myArray, 6) // 5
//    Hint:
//    Use the formula (n * (n + 1)) / 2 which  calculates the sum of the first n natural numbers.

    public static void main(String[] args) {
      int []  myArray = {1,3,4,5,6,7};
        System.out.println(findMissingNumber(myArray));
    }

    public static int findMissingNumber (int [] nums){
        //(5 * (5 +1)) / 2
        // (30 /2) = 15
        //(6 * (6+1)) /2
        // (42 /2) = 21
        //21 -15 = 6
        int n = nums[nums.length - 1];
        int expectedSum = (n * (n + 1)) / 2;
        int sum = 0;
        for(int num : nums){
            sum += num;
        }
        return expectedSum - sum;
    }
}
