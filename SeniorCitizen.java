package controlstatements;

import java.util.Scanner;

public class SeniorCitizen {

	public static void main(String[] args) {
		

		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the person age:");
		int age = sc.nextInt();
		
		if(age==65 || age >=65) {
			
			System.out.println("The person is Senior Citizen");
	
		}
	
		else {
			
			System.out.println("The person is Not a Senior Citizen");
		}
	
	}
	


}
