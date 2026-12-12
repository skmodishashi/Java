// merging of two sorted arrays
public class merge {
 public static void main(String[] args) {
    int[] a = {11,33,42,71};
    int[] b = {26,54,69,81,93};
    int[] c = new int[a.length+b.length];
    int i=0,j=0,k=0;
    //merging
    while(i<a.length && j<b.length){
       if(a[i]<=b[j]){
         c[k]=a[i];
         i++; k++;
       }
       else{
         c[k] = b[j];
         j++; k++;
       }
    }
    if(i==a.length){ // a is smaller in length so continue with b
         while(j<b.length){
            c[k] = b[j];
            j++; k++;
         }
       }
    if(i==b.length){ // b is smaller in length so continue with a
         while(j<a.length){
            c[k] = a[i];
            i++; k++;
         }
       }

    for (int ele : c) {
      System.out.print(ele+" ");
    }

 }   

}
    