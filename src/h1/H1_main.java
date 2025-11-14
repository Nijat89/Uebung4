package h1;

public class H1_main {

	public static void main(String[] args) {

		int zone = 7;
		double price = 0.0;

		switch (zone) {

		case 1:
			price = 2.0;
			break;
		case 2:
			price = 2.00 + 0.35;
			break;
		case 3:
		case 4:
			price = 2.00 + 0.5;
			price = 2.00 + 0.5;
			break;
		case 5:
			price = 2.00 + 0.70;
			break;
		default:
			price = 4.0;
			break;
		}
		 System.out.println("Zonen: " + zone);
	     System.out.println("Preis: " + price + " €");
	}

}
