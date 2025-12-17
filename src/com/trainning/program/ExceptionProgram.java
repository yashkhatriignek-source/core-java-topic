package com.trainning.program;

public class ExceptionProgram {
	
	public int getData(int[] arr,int index) throws ArrayIndexOutOfBoundsException {
		
		return arr[index];
	}
	
	public void division(int a, int b) throws CustomException {
		if(a==0 || b==0) {
			throw new CustomException("Number is not divided by zero");
		}
		int ans = a/b;
		System.out.println(ans);
	}
}
