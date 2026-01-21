class SumOfStringDigits{
	public static void main(String []  args){
		String s = "India123";
		int sum = 0;
		System.out.print("1.Entered String : "+s+"\n2. Existing numbers in the string : ");
		for(int i=0; i<s.length(); i++){
			if(s.charAt(i)>='0' && s.charAt(i)<='9'){
				System.out.print(s.charAt(i)+" ");
				sum = sum + (s.charAt(i) - '0');
			}
		}
		System.out.print("\n\nSum of the digits : "+sum);
	}
}
