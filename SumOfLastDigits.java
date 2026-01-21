//Program for adding last digits of two numbers : 
import java.util.Scanner;
import java.lang.Math;

class SumOfLastDigits{
public static void main(String[] args){
Scanner s=new Scanner(System.in);
int a=s.nextInt();
int b=s.nextInt();
int sum=Math.abs((a%10)+(b%10));
System.out.print(sum);
}
}

//code section to be written for the above program :
//int frst=Math.abs(a%10);
//int sec=Math.abs(b%10);
//int sum=frst+sec;
//return sum;