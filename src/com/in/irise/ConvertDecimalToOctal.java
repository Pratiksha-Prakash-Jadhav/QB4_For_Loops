package com.in.irise;

public class ConvertDecimalToOctal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int decimalnum=10,i=1;
		long octalnum=0;
		
		for(;decimalnum!=0;decimalnum/=10)
		{
			int remainder=decimalnum%8;
			octalnum=octalnum+remainder*i;
			i*=10;
		}
		System.out.println("Converting Decimal To Octal is: "+octalnum);
	}

}
