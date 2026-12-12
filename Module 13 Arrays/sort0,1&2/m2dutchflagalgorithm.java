// method 2 name dutch flag algorithm
// 3 pointer method


public class m2dutchflagalgorithm {
    public static void swap(int[] arr,int l,int m){
        int temp = arr[l];
        arr[l] = arr[m];        // swap function
        arr[m] = temp;    
    }

    public static void main(String[] args) {
        int[] arr = {1,2,0,1,2,0,1,0,2,1};
        int n = arr.length,low=0,mid=0,high=n-1;
        while(mid<=high){
            if(arr[mid]==0){
               swap(arr, low, mid);
                mid++;low++;
            }
            else if(arr[mid]==1) mid++;
            else { //arr[0]==2 
               swap(arr, mid, high);
                high--;
            } 
            }
            for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
            }
    }
}
