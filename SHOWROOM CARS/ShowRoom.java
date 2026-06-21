package showRoom;
import java.util.Scanner;
public class ShowRoom {
	Node first=null, last=null;
	Scanner cin=new Scanner(System.in);

	public void AddCar() {
		Node n=new Node();
		n.data.input();
		if(first==null) {
			first=n;
			last=n;
		}else {
			last.nextAddress=n;
			last=n;
		}
	}
	
	//...........-----***^^^****------.............\\
	
	public void display() {
		if(first==null) {
			System.out.println("No car  in showRoom!");
		}else {
			Node temp=first;
			while(temp!=null) {
				temp.data.display();
				temp=temp.nextAddress;
			}
		}
	}
	
	//...........-----***^^^****------.............\\
	
	public void displayCount() {
		if(first==null) {
			System.out.println("No car  in showRoom!");
		}else {
			System.out.println(">>>>>>>>>>>>>>Total cars: "+first.data.count);
		}
	}
	
	//...........-----***^^^****------.............\\
	
	
	public void deleteCar() {
		int c=0;
		if(first==null) {
			System.out.println("No car  in showRoom!");
		}
		else {
			System.out.println("Enter RegNo:");
			int regNo=cin.nextInt();
			Node pre=first;
			Node curr=first;
			while(curr!=null) {
				if(regNo==curr.data.regNo) {
					
					c=1;
					break;
				}
				pre=curr;
				curr=curr.nextAddress;
			}
			if(c==1) {
				if(first==last) {
					first=null;
					last=null;
				}
				else if(curr==last) {
					last=pre;
					last.nextAddress=null;
				}
				else if(curr==first) {
					first=first.nextAddress;
				}
				else {
					pre.nextAddress=curr.nextAddress;
					curr.nextAddress=null;
				}
			}
			else {
		
            	System.out.println("----Car not found----");
            }
		}
		
		}
	
	//...........-----***^^^****------.............\\
	
	public  void search() {
	    int c=0;
	    cin.nextLine();
		System.out.println("Enter Model:");
		String model=cin.nextLine();
		if(first==null) {
			System.out.println("No car  in showRoom!");
		}
		else {
		Node temp=first;
		while(temp!=null) {
			if(model.equalsIgnoreCase(temp.data.model)) {
				c=1;
			}
			temp=temp.nextAddress;
		}
		if(c==1) {
			System.out.println(" car  of model "+model+" available");
		}
		else if(c==0) {
        		System.out.println("No car havig model "+model+" available");
        		}
		}
	}
	
	//...........-----***^^^****------.............\\
	public void updatePrice() {
		if(first==null) {
			System.out.println("No car  in showRoom!");
		}else {
		Node temp=first;
		System.out.println("Enter model:");
		String model=cin.nextLine();
		int flag=0;
		   System.out.println(" Enter new price:");
			float price=cin.nextFloat();
		while(temp!=null) {
		  if(model.equalsIgnoreCase(temp.data.model)) {
			
				temp.data.price=price;
				flag=1;
			 }
			temp=temp.nextAddress;
		}
		if(flag==1) {
			System.out.println("updated successfully");
		}else {
		System.out.println("Model not found!");
		}
		}
}
	
	//...........-----***^^^****------.............\\
	    public void findMaxCarByPrice() {
	        if (first == null) {
	            System.out.println("No car in showRoom!");
	        } else {
	            Node temp = first;
	            Car maxCar = temp.data;

	            while (temp != null) {
	                if (temp.data.price > maxCar.price) {
	                    maxCar = temp.data;
	                }
	                temp = temp.nextAddress;
	            }

	            System.out.println("msximun car is:" + maxCar.make +"   having" + maxCar.model +"   model no");
	            
	        }
	    }

		//...........-----***^^^****------.............\\
	    public void findMinCarByPrice() {
	        if (first == null) {
	            System.out.println("No car in showRoom!");
	        } else {
	            Node temp = first;
	            Car minCar = temp.data;

	            while (temp != null) {
	                if (temp.data.price < minCar.price) {
	                    minCar = temp.data;
	                }
	                temp = temp.nextAddress;
	            }

	            System.out.println("minimum car is:" + minCar.make +"   having" + minCar.model +"   model no");
	        }
	}
		//...........-----***^^^****------.............\\
}
