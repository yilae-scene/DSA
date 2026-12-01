public class BuySellStock {
    /*
    You are given an array prices where prices[i] is
    the price of a given stock on the ith day.
    You want to maximize your profit by choosing a
    single day to buy one stock and choosing a different day
    in the future to sell that stock. Return the maximum profit you can achieve from this transaction.
     If you cannot achieve any profit, return 0.
        Example:
        Input: prices = [7, 1, 5, 3, 6, 4]
        Output: 5
        Explanation: Buy on day 2 (price = 1) and sell on day 5 (price = 6), profit = 6-1 = 5.
     */
    public static void main(String[] args) {
        System.out.println(maxProfit(new int[] {1,1,1,1,1}));
    }
    public static int maxProfit(int [] arr){
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int startIndex = 0;
        int dayB = 0;
        int dayS = 0;
        for(int i = 0; i < arr.length; i++){
            if(min > arr[i]){
                min = arr[i];
                dayB = i + 1;
                startIndex = i;
            }
        }
        for(int i = startIndex; i < arr.length; i++){
            if(max < arr[i]){
                max = arr[i];
                dayS = i + 1;
            }
        }
        System.out.println("the date to buy stock is on "+dayB + " and day to" +
                " sell is "+dayS);
        return max - min;
    }
}
