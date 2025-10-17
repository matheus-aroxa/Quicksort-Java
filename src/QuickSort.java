import java.util.Arrays;

public class QuickSort {
    public static void main(String[] args) {
        int[] arr = { 5, 6, 11, 1, -24 };
        quicksort(arr, 0, arr.length - 1);
        System.out.println("Array ordenado: " + Arrays.toString(arr));
    }

    static void quicksort(int[] arr, int l, int r) {
        if (l < r){
            int p = partition(arr, l, r);
            quicksort(arr, l, p-1);
            quicksort(arr, p + 1, r);
        }
    }

    private static int partition(int[] arr, int l, int r){
        int pivot = arr[r];
        int i = l - 1;
        for(int j = l; j < r; j++){
            if(arr[j] <= pivot){
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, r);
        return i + 1;
    }

    private static void swap(int[] arr, int i, int j){
        int x = arr[j];
        arr[j] = arr[i];
        arr[i] = x;
    }
}
