package homeassignmentweek1;

public class Primenumber {
	public static void main(String[] args) {
		int num = 3;
		boolean prime = true;
		for (int i =2 ; i < num ; i++ )
			if(num % i == 0) {
				prime = false;
				break;
			}
	
	if (prime == true) {
		System.out.println("Prime number");
	}else
			System.out.println("Not Prime number");
			}
	}


