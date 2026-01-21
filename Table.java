import java.util.Scanner;

class Table{
	public static void main(String[] args){
		Scanner obj=new Scanner(System.in);
		System.out.print("Enter n value : ");
		int n=obj.nextInt();
		System.out.println(n+"th Table :");
		for(int i=1;i<=20;i++){
			System.out.println(n+" x "+i+" = "+n*i);
		}
	}
}