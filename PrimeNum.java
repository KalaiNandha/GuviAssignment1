package controlstatements;

import java.util.Scanner;

public class PrimeNum {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a number:");

        int num=sc.nextInt();
        
        //Approach 1
        
    /*    boolean prime=true;
        for(int i=2;i<num;i++) {
        	
        	if(num%i==0) {
        		prime=false;
        		break;
        	}
        }
		
		System.out.println(prime);   */
        
        //Approach 2
        
        int count=0;
        
        if(num>1) {
        	
        	for(int i=1;i<=num;i++) {
        		
        		if(num%i==0) 
        			count++;
        	}
        	
        	if(count==2) {

            	System.out.println("It's a prime number:");
            
        	}
        	 else {
             	System.out.println("Not a prime number:");
             }
        }
        else {
        	System.out.println("Not a valid number:");
        }
        
	}

}
