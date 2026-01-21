import java.util.Scanner; 
class ArrayElements { 
public static void main(String[] args) { 
Scanner scanner = new Scanner(System.in); 
System.out.println("Enter the number of elements in the array:"); 
int n = scanner.nextInt(); 
int[] arr = new int[n]; 
System.out.println("Enter " + n + " elements:"); 
for (int i = 0; i < n; i++) { 
arr[i] = scanner.nextInt(); 
} 
System.out.println("The array elements are:"); 
for (int i = 0; i < arr.length; i++) { 
System.out.println(arr[i]); 
} 
} 
} 