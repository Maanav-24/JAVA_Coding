import java.util.Scanner;

class Swap2{
	public static void main(String[] args){
		Scanner obj=new Scanner(System.in);
		System.out.print("Enter 1st number : ");
		int a = obj.nextInt();
		System.out.print("\nEnter 2nd number : ");
		int b = obj.nextInt();
		System.out.print("\nBefore swapping : \nNumber1 : "+a+"\nNumber 2 : "+b);
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.print("\nAfter swapping : \nNumber1 : "+a+"\nNumber 2 : "+b);
	}
}
