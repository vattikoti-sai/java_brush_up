package exceptionHandling;

import java.util.Scanner;


class InvalidAgeException extends Exception{
	InvalidAgeException(String s){
		super(s);
	}
}
class InvalidAmountException extends RuntimeException{
	InvalidAmountException(String s){
		super(s);
	}
}


public class BusTicketExceptionHandling {

	public static void main(String[] args) throws InvalidAgeException {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("main method started ");
          System.out.println("enter ur name: ");
        String name=  sc.nextLine();
        System.out.println("enter ur age : ");
        int age=  sc.nextInt();
        System.out.println("enter ur salary  : ");
        double sal=  sc.nextDouble();
       try {
    	   if(age<=0) {
           	throw new InvalidAgeException("check ur age ");
           }
    	   if(sal<=0) {
    		   throw new InvalidAmountException("check ur salary");
    	   }
    	   
       }
       
       catch(InvalidAmountException ae1) {
     	  System.out.println( ae1.getMessage());;
        }
       
        
          
	}

}
