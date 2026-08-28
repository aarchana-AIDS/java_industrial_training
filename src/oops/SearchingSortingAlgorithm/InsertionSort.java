package oops.SearchingSortingAlgorithm;

public class InsertionSort {
    static void insertionSort(int[] arr){
        for(int i=1;i<arr.length;i++){
            int key=arr[i];  //i is the keyword
            int j=i-1;  //j is the first element or sorted first element
            while(j>=0 && arr[j]>key){  //j is temp variable
                arr[j+1]=arr[j]; //major operation outside the loop
                j--;
            }
            arr[j+1]=key;

        }
    }
    public static void main(String[] args) {
        int[] arr={4,7,5,9,2};
        insertionSort(arr);
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i] +" ");
        }
    }
}

