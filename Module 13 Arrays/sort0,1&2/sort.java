public class sort {
    public static void main(String[] args) {
        int[] arr = {1,2,0,1,2,0,1,0,2,1};
        int n = arr.length,noof0=0,noof1=0;
        for(int i=0;i<n;i++){
            if(arr[i]==0) noof0++;
            if(arr[i]==1) noof1++;
        }
        for(int i=0;i<n;i++){
            if(i<noof0) arr[i]=0;
            else if(i<noof1+noof0) arr[i]=1;
            else arr[i]=2;
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
