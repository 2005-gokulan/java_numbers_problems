package index;

public class rev_addTocount {
public static void main(String[] args) {
		
		int num =1234234;
		
		int index =0;
		int sum=0;
		
		while(num!=0) {
			 if (index%2==0)sum+=num%10;
			 index++;
			 num/=10;
			 
		}
		System.out.println(sum);

	}

}
