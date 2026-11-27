import java.util.Arrays;

public class Merge{
    public static void MergeSort(int arr[], int si, int end){
        if(si>=end){
            return;
        }
        int mid = si +( end -si) /2;
        MergeSort(arr, si, mid);
        MergeSort(arr,mid+1,end);

        me(arr,si,mid,end);
    }

    public static void me(int arr[], int si, int mid, int end){
        int temp[] = new int[end - si + 1];
        int i = si;
        int j = mid+1;
        int k = 0;

        while (i <=mid && j<=end) {
            if(arr[i] < arr[j]){
                temp[k] = arr[i];
                i++;
            }
            else{
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        while(i<=mid){
            temp[k++] = arr[i++];
        }
        while (j<=end) {
            temp[k++] = arr[j++];
            
        }

        for(k=0, i=si; k<temp.length;k++,i++ ){
            arr[i] = temp[k];
        }
    }

    public static void main(String args[]){
        int arr[] = {2,6,7,1,9,5};
        MergeSort(arr,  0, arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
}