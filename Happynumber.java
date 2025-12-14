package Student;

public class Happynumber {
	
	public static String cheackhappy(int num) {
		int sum =0;
		while(num!=0) {
			sum +=(num%10)*(num%10);
			num/=10;
			
			if (num==0) {
				if(num <=9) {
					if(num ==1) {
					return "happy no";
					}
				else {
					return "not a happy no";
					
				}
				
			}else {
				sum=num;
				sum =0;
			}
				
		}
		
	}return " ";
	}
	public static void main(String[] args) {
		int num =21;
		System.out.println(cheackhappy(num));
		

	}

}
