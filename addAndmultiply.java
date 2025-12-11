package index;

public class addAndmultiply {
  public static void main(String[] args) {
		
		int num =1234;
		
		int sum =0;
		int mult =1;
		
		
		  
		while(num!=0) {
			int last =num%10;
		    sum += last;
			mult *= last;
			 num/=10;
			 
			
			
		}
		System.out.println("sum"+" "+sum);
		System.out.println("mult"+" "+mult);
 

}
}
