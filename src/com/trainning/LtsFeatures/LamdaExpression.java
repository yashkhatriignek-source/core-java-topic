package com.trainning.LtsFeatures;

public class LamdaExpression {

	public static void main(String[] args) {
		
		Human human = (steps) -> System.out.println("Walking steps: "+ steps);
		human.walkSteps(1020);
		
		MathInterface mathInterface= (a, b)->{	
			return a+b;
		};
		int ans =mathInterface.Sum(12, 8);
		System.out.println(ans);
	}
}

