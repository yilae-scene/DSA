public class TwoDimensionalArray {
    int arr[][] = null;

    public TwoDimensionalArray(int rowsLength, int colsLength){
        this.arr = new int[rowsLength][colsLength];
        int add = 0;
        for(int row = 0; row < arr.length; row++){
            for(int col = 0; col < arr[row].length; col++){
                arr[row][col] = add++;
            }
        }
    }

    public void traverse(){
        int rows = 0;
        for(int row = 0; row < arr.length; row++){
            rows++;
            System.out.print("row "+rows+":");
            for(int col = 0; col < arr[row].length; col++){
                System.out.print(" "+arr[row][col]);
            }
            System.out.println();
        }
    }

    public String searchValue(int value){
        for(int row = 0; row < arr.length; row++){
            for(int col = 0; col < arr[row].length; col++){
                if(arr[row][col] == value){
                    arr[row][col]= Integer.MIN_VALUE;
                    return "value "+value+" has been deleted";
                }
            }
        }
        return "value not found";
    }
}

class ArrayProject {

}
