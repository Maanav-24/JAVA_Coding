public class Fact {
    static long fact(int n){
        if(n==0||n==1)
        return 1;
        else{
            return n*fact(n-1);
        }
    }
    public static void main(String [] args){
        long ans = fact(0);
        System.out.println("0!= "+ans);
        ans = fact(1);
        System.out.println("1!= "+ans);
        ans = fact(2);
        System.out.println("2!= "+ans);
        ans = fact(3);
        System.out.println("3!= "+ans);
        ans = fact(5);
        System.out.println("5!= "+ans);
        ans = fact(20);
        System.out.println("20!= "+ans);

    }
    
}
