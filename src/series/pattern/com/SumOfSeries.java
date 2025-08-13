package series.pattern.com;

public class SumOfSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	 int i,num=2;
	 double sum=0.0;
	 
	 for(i=1;i<=num;i++)
	{
		 sum=sum+1.0/i;
	}
	 System.out.println("Sum of Series: "+sum);
  }

}
