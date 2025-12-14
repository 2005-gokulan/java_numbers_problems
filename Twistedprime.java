package Student;

public class Twistedprime {
	
	public static String checkPrime(int num) {

		int i = 2;

		for (; i <= num; i++)
			if (num % i == 0)
				break;

		return i == num ? "Prime" : "Not a prime";
	}
	
	
	public static int revNumber(int num) {
		int rev = 0;
		while (num != 0) {
			rev = rev * 10 + num % 10;
			num /= 10;
		}
		return rev ;
	}

	public static String twistedPrime(int num) {
		if (checkPrime(num) == "Not a prime")
			return "Not Twisted";

		if ("Prime" == checkPrime(revNumber(num)))
			return "twisted prime";
		else
			return "Not twisted";

	}


	
	
public static void main(String[]args) {
	int num =19;
	System.out.println(twistedPrime(num));
	
	
	
	
	
	}
}
