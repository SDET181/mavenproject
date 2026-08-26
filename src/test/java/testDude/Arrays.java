package testDude;

public class Arrays {

	public static void main(String[] args) {
	 // declaration of array 
		int[] numbers =  {10,20,30,40,50};
		System.out.print("Array Elements: ");
		
		// displaying numbers of array 
		for(int i=0;  i<numbers.length;i++) {
			System.out.println(numbers[i]);
			
		}
		// calculation of average 
		int sum =0;
		for(int num : numbers) {
			sum +=num;
			}
		  System.out.println("The sum of numbers : " + sum);
		double average = (double)sum/numbers.length ;
		 System.out.println("The average of numbers : " + average);
		//  calculate highest and smallest number 
            
          int largest = numbers[0];
          int smallest = numbers[0];
         for (int num : numbers) {
        	 if(num>largest) {
        		 largest =num;
        		 if(num<smallest) {
        			 smallest = num;
        		 }
        	 }
         }
        	 
        	System.out.println("The larget number is " + largest);
        	System.out.println("The smallest number is " + smallest);
         }
	}


       
