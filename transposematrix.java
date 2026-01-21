import java.util.Scanner;
class transposematrix{
    public static void main(String[] args){
       Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number Rows:");
        int m=sc.nextInt();
        System.out.println("Enter the number column:");
        int n=sc.nextInt();
        int [][]arr=new int[m][n];
        System.out.println("Enter the number of Elements");
        for(int i=0;i<m;i++){
           for(int j=0;j<n;j++){

                arr[i][j]=sc.nextInt();
                }
        }
        System.out.println("Elements");
        for(int i=0;i<m;i++){
           for(int j=0;j<n;j++){
                System.out.print(arr[j][i]+" ");
            } 
        System.out.println();
        }
}
}