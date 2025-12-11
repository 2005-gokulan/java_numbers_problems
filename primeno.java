package index;

public class primeno {
		
		public static void main(String[]args) {
			
			int num =8;
			int count =0;
			for(int i =1;i<=num;i++) {
	             if (num%i==0)count++;
	             }
			System.out.println(count==2? "prime number":"not prime numbers");
			
			
		}

	}

