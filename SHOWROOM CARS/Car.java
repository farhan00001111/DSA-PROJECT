package showRoom;
import java.util.Scanner;
public class Car {
	String model,make;
	int regNo;
	float price;
	static int count=0;
	public void input(){
		Scanner cin=new Scanner(System.in);
		System.out.println("Enter car Model:");
		this.model=cin.nextLine();
		System.out.println("Enter car Name:");
		this.make=cin.nextLine();
	   System.out.println("Enter regNo: ");
		this.regNo=cin.nextInt();
		System.out.println("Enter price in rupees:");
		this.price=cin.nextFloat();
		count=count+1;
	}

	public void display(){
		System.out.println("_________________");
	   System.out.println("--Model: "+	this.model);
		System.out.println("--Name: "+this.make);
	   System.out.println("--regNo: "+this.regNo);
	   System.out.println("--price in rupees: "+this.price);
	   System.out.println("_________________");
	}

	public void count() {
		System.out.println("Total cars are: "+count);
	}
}
