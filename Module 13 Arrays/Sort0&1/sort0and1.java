

public class sort0and1 {
    public static void main(String[] args) {
        int[] arr = {1,0,1,0,0,1,1,0,1,0,0};
        int noof0s = 0,n = arr.length;
        for(int i=0;i<n;i++){
           if(arr[i]==0){noof0s+=1;}
            }

        for(int i = 0;i<n;i++){
            if(i<noof0s){arr[i]=0;}
            else arr[i]=1;
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}


// m2 Arrays.sort(arr);  -->> direct method