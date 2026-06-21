package showRoom;
import java.util.Scanner;
public class Main {
	
	static Scanner s = new Scanner(System.in);

		public static void main(String[] args) {
			ShowRoom car=new ShowRoom ();
			int c = 0;
			System.out.println("					Car show Room");
			do {
				System.out.println("Press 1 to add car in showroom :");
				System.out.println("Press 2 to display all cars :");
				System.out.println("Press 3 to display total cars :");
				System.out.println("Press 4 to sell car from showroom:");
				System.out.println("Press 5 to Update price of a car:");
				System.out.println("press 6 to  search car from showroom:");
				System.out.println("Press 7 to find car with maximum price:");
				System.out.println("Press 8 to find car with minimum price:");
	            System.out.println("Press 9 to exit:");
	            System.out.print("Enter your option: ");
				c=s.nextInt();
				System.out.println("--------------------------------------------");
				if (c == 1) {
					car.AddCar();
				} else if (c == 2) {
					car.display();
				} else if (c == 3) {
					car.displayCount();
				} else if (c == 4) {
			    car.deleteCar();
				}else if (c == 5) {
	                car.updatePrice();
				}else if (c == 6) {
	                car.search();
	                }else if(c==7){
	                	car.findMaxCarByPrice();
	                }
	                else if (c == 8) {
	                	 car.findMinCarByPrice();
	                } else if (c == 9) {
	                   }
	                else {
					System.out.println("INVALID CHOICE!!");
				}
			} while (c != 9);
			System.out.println("THANK YOU!! GOOD BYEEEEEEEEEE .....");
		} 
	}

