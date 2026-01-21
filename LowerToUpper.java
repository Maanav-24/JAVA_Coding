class LowerToUpper{
public static void main(String [] args){
String z = "hacker";
System.out.println("Entered string: "+z);
char[] ch = z.toCharArray();
for(int i=0;i<ch.length;i++){
if(ch[i]>='a' && ch[i]<='z'){
ch[i] = (char) (ch[i]-32);
}
}
String str = new String(ch);
System.out.println("Converted new string: "+str);
}
}
