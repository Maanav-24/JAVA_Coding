public class Fib {
    static int fib_dp(int n){
        int a=0;
        int b=1;
        int i=2;
        int c=0;
        
        while(i<=n){
            c = a+b;
            a = b;
            b = c;
            i++;
        }
        return c;
    }
    public static void main(String [] args){
        int ans = fib_dp(0);
        System.out.println(ans);
        ans = fib_dp(1);
        System.out.println(ans);
        ans = fib_dp(2);
        System.out.println(ans);
        ans = fib_dp(3);
        System.out.println(ans);
        ans = fib_dp(4);
        System.out.println(ans);
        ans = fib_dp(5);
        System.out.println(ans);

    }
    
}
