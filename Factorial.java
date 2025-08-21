package controlstatements;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		
		
    // Scanner sc=new Scanner(System.in);
		
	//	System.out.println("Enter a number:");

  //      int num=sc.nextInt();
		
		int num =5;
		
        long factorial=1;
        
        
        for(int i=1;i<=num;i++) {
        	
        	factorial=factorial*i;
        }
        
        System.out.println("The factorial of given number is:"+factorial);
	}

}
