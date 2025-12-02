/*package gr.aueb.cf.cf9.ch6;

public class SelectionSort {
    public static void main(String[] args) {

    }
    public  static int[] selectSort(int[]arr){
        int minPosition = 0;
        int minValue  = 0;

        for (int i = 0; i< arr.length; i++){

            minPosition = 1;
            minValue = arr[minPosition];

            for (int j = i+1; j < arr[i].length; j++){
                if (arr[j] < minValue){
                    minPosition = j;
                    minValue = arr[minPosition];
                }
            }
            swap(arr,minPosition,i);
        }
        return arr;
    }

    public  static void swap(int[]arr,int i , int j ){
        int tmp= arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;

    }
    public  static  void printArray(int[]arr){
        for ( int item : arr){
            printArray(arr);
        }
    }
}
*/