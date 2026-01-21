public class StarPattern1 {
    public static void main(String[] args) {
        int n = 5;  // number of rows
        for (int i = 1; i <= n; i++) {
            for(int k=1;k<=n-i;k++){
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }   
            for (int s = 1; s <= i; s++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
