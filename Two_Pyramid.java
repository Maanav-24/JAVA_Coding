//import java.util.*;
public class Two_Pyramid{
    public static void main(String args[]){
        //Scanner sc=new Scanner(System.in);
        int n=5;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;i++){
                System.out.print(" ");
            }
            for(int k=1;k<=i;k++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}