package testDude;

public class electionCriteria {

	public static void main(String[] args) {
		
		    
		        int age = 7;  // you can vary the age for testing 
		        boolean hasValidID = true; // You can change this to true for testing

		        if (age >= 18) {
		            if (hasValidID) {
		                System.out.println("Eligible to vote.");
		            } else {
		                System.out.println("Eligible by age but does not have valid ID.");
		            }
		        } else {
		            System.out.println("Not eligible to vote.");
		        }
		    }
		}


	


