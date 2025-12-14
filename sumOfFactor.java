package Student;

public class sumOfFactor {
	
	public static int check(int num) {
		int sum =0;
		for(int i =1;i<=num;i++) if (num%i==0)
			sum+=i;
		return sum;
		
	}

	public static void main(String[] args) {
		int num=8;
		
		System.out.println(check(num));
		 
		

	}

}
