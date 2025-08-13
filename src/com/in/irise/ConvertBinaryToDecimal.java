package com.in.irise;

public class ConvertBinaryToDecimal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        int binarynum=1100,decimalnum=0,base=1;

       for(;binarynum!=0;binarynum/=10)
        {
           int digit=binarynum%10;
           decimalnum=decimalnum+digit*base;
           base=base*2;
        }
        System.out.println("Converting  Binary To Decimal is: "+decimalnum);
	}

}
