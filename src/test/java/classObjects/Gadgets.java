package classObjects;

public class Gadgets {

	public static void main(String[] args) {
		smartPhone x = new smartPhone();
          x.model_name = "Note";
          x.brand_name = "Samsung";
          x.price = 25000;
          x.colour = "Black";
          x.Screensize_inches  = 6;
          
          x.TurnOff();
          x.call();
          x.Details();
	}

}
