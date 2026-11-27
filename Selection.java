public class Selection {
    public static void sele(int arr[]){

        for(int i = 0; i<arr.length-1; i++){
            int min = i;
            for(int j=i+1;j<=arr.length-1;j++){
                if(arr[min] > arr[j]){
                    min = j;
                
                }
            }
            
        }
    }

    public static void main(String[] args) {
        int[] arr = {2,1,7,5,8};
        sele(arr);
        System.out.println(java.util.Arrays.toString(arr));
    }
}
