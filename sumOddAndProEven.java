package index;

public class sumOddAndProEven {
	public static void main(String[] args) {
		int num =1234;
		int sum =0;
		int pro = 1;
		
		while(num!=0) {
			int last =num %10;
			
			if (last %2==0)
			sum+=last;
			
			else pro *=last %10;
			num/=10;
		}
		System.out.println("sum of even"+" "+sum);
		System.out.println("pro of odd"+ " "+pro);
		
		

	}

}
