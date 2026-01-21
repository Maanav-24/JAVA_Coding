class SumOfDigits{
public static void main(String [] args){
int num=123;
int sum=0;
while(num>=10){
int temp=num; 
while(temp>0){
int d=temp%10;
sum=sum+d;
temp=temp/10;
}
num=sum;
}
System.out.println(num);
}
}