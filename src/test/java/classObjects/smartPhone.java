package classObjects;

public class smartPhone {
	String model_name;
	String brand_name;
	int price;
	int Screensize_inches;
	String colour;
	
	
	public smartPhone() {
	//  constructor
		model_name = "Note10";
		brand_name= "Samsung";
		 price = 50000;
		 Screensize_inches= 6;
		String colour = "black";
		
	}

	public static void main(String[] args) {
		

	}

	public void Details() {
	System.out.println("The model name is "+ model_name);
	System.out.println("The brand name "+ brand_name);
	
}
	
 public void TurnOff() {
	System.out.println("Smart phone is turning off");
}

 public void call() {
	System.out.println("Smart phone is turning on");
}





}
