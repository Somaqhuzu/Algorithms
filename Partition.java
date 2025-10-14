import java.util.Arrays;

public class Partition{
    public static void main(String[] args){
        int[] array = new int[]{10,-1,-2,31,312,-4,1,23};
        //int pos = Lomuto(array,0,array.length);
        //int posH = Hoare(array,0,array.length);
        //System.out.println(pos);
        //System.out.println(posH);
        int kth = QuickSelect(array,0,array.length,7);
        System.out.println(kth);
        QuickSort(array,0,array.length);
        System.out.println(Arrays.toString(array));
    }

    public static int Lomuto(int[] array, int low,int high){
        int pivot = array[low];
        int k = low;
        for(int j = low + 1;j< high;j++){
            if(array[j] < pivot){
                k++;
                int temp = array[k];
                array[k] = array[j];
                array[j] = temp;
            }
        }

        int temp = array[low];
        array[low] = array[k];
        array[k] = temp;

        return k+1; 
    }

    public static int Hoare(int[] array,int low, int high){
        int pivot = (low+high)/2;
        int i = low-1;
        int j = high;

        while(true){
            i += 1;
            while( i<high && array[i] < array[pivot]){
                i++;
            }

            j -= 1;
            while( j > low && array[j] > array[pivot]){
                j --;
            }

            if( i >= j){
                return j;
            }

            int temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
    }

    public static int QuickSelect(int[] array,int low,int high,int k){
        if( low == high){
            return array[high];
        }

        int pivotIndex = Lomuto(array,low,high);

        if( pivotIndex == k){
            return array[k];
        }
        else if( pivotIndex > k){
            return QuickSelect(array,low, pivotIndex-1,k);
        }
        else{
            return QuickSelect(array,pivotIndex+1,high,k);
        }
    }

    public static void QuickSort(int[] array,int low,int high){
        if( low < high){
            int pivotIndex = Hoare(array,low,high);
            QuickSort(array,low,pivotIndex-1);
            QuickSort(array,pivotIndex+1,high);
        }
    }
}