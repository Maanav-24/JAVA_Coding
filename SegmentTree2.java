import java.util.*;
public class SegmentTree2 {
    private int[] tree;
    private int[] arr;
    private int n;
    public SegmentTree2(int[] inputArr){
        this.arr = inputArr;
        this.n = inputArr.length;
        this.tree = new int[4*n];
        build(0,0,n-1);
    }
    private void build(int node, int start, int end){
        if(start==end){
            tree[node] = arr[start];
        }
        else{
            int mid = (start+end)/2;
            build(2*node+1,start,mid);
            build(2*node+2,mid+1,end);
            tree[node] = tree[2*node+1]+tree[2*node+2];
        }
    }
    public int query(int queryStart, int queryEnd){
        return query(0, 0, n-1, queryStart, queryEnd);
    }
    private int query(int node, int start, int end, int queryStart, int queryEnd){
        //curr seg outside range case1
        if(start>queryEnd || end<queryStart){
            return 0;
        }
        //curr seg inside range case2
        else if(start>=queryStart && end<=queryEnd){
            return tree[node];
        }
        //curr seg partially overlaps case3
        else{
            int mid = (start+end)/2;
            int s1 = query(2*node+1, start, mid, queryStart, queryEnd);
            int s2 = query(2*node+2, mid+1, end, queryStart, queryEnd);
            return s1+s2;
        }
    }
    public void update(int ind, int val){
        update(0,0,n-1,ind,val);
    }
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the array size: ");
        int n = sc.nextInt();
        System.out.println("Enter the array elements: ");
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        SegmentTree2 st = new SegmentTree2(arr);
        System.out.println("The Segment Tree Sum query of range = "+st.query(1,3));
    }
}
