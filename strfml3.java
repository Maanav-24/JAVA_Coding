public class strfml3 {
    public static void main(String args[]){
        String s = "Veltech";
        String first = s.substring(0,3);
        int mid = s.length()/2;
        String middle = s.substring(mid-1,mid+2);
        String last = s.substring(mid+1,s.length());
        System.out.println(first);
        System.out.println(middle);
        System.out.println(last);
    }
    
}
