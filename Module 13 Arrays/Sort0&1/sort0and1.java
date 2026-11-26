

public class sort0and1 {
    public static void main(String[] args) {
        int[] arr = {1,0,1,0,0,1,1,0,1,0,0};
        int n = arr.length;

        //m1
        int noof0s = 0;
        for(int i=0;i<n;i++){
           if(arr[i]==0){noof0s+=1;}
            }

        for(int i = 0;i<n;i++){
            if(i<noof0s){arr[i]=0;}
            else arr[i]=1;
        }

        //m2
        // int i=0,j=n-1;
        // while (i<j) {  // i==low   j==high
        //     if(arr[i]==0) i++;
        //     if(arr[j]==1) j--;
        //     if(i<j && arr[i]==1 && arr[j]==0){ //i<j is used to overcome when no of 0 = no of 1 and in middle 01 case 
        //         arr[i]=0;
        //         arr[j]=1;
        //         i++;
        //         j--;
        //     }

        }

        // m3 Arrays.sort(arr);  -->> direct method

        for(int k=0;k<n;k++){
            System.out.print(arr[k]+" ");
        }
    }
}

