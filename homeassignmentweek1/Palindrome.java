package homeassignmentweek1;

public class Palindrome {
	public static void main(String[] args) {
		int input = 1221;
		int output = 0;
		int rev;
		for ( int i= input ; i>0 ; i=i/10)
		{
			rev=i%10;
			output=(output*10)+rev;
			System.out.println("output"+output);
			 if (input==output)
				 System.out.println("Number is palindrome");
			 else
				 System.out.println("Number is not palindrome");
		}
		
	}

}
