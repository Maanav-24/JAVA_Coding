import java.util.*;
public class IC {
    static int MergeC(int[] arr, int l, int r, int m){
        int n1 = m-l+1;
        int n2 = r-m;
        int[] left = new int[n1];
        int[] right = new int[n2];
        for(int i=0;i<n1;i++){
            left[i] = arr[i+l];
        }
        for(int j=0;j<n2;j++){
            right[j] = arr[m+1+j];
        }
        //while(i<n1 && j<n2){
            //if(left[i]<=right[j]){
                
            }
}








    static int InvC(int[] arr, int l, int r){
        int res = 0;
        int m = (r+l)/2;
        if(l<r){

        }
    }
    
}
