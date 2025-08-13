package series.pattern.com;

public class TribonacciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        
		int num=4;
		int first=0,
		second=1, //Second value 1 or 0 you can use 
		third=1;
		
		
		System.out.println("Tribonacci Series: ");
		for(int i=1;i<=num;i++)
		{
			int tribonacci=first+second+third;
		
		
		first=second;
		second=third;
		third=tribonacci;
		
	System.out.println(tribonacci);
		}
	}

}
