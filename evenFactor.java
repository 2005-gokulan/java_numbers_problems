package Student;

public class evenFactor {
	
	
	public static int checkeven(int num) {
		int count =0;
		for(int i =1;i<=num;i++) {
			if (num%i==0) {
				if(i%2==0) count++;
				
			}
		}return count;
		
		
	}

	public static void main(String[]args) {
		int num =122;
		System.out.println(checkeven(num));
	}
}
