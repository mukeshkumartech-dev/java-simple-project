package learnsomething;
import java.util.Scanner;

public class restaurant {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int price = 0;
        int dish,combos;

        System.out.println("*** Welcome to My Restaurant ***");
        System.out.println("1. Veg");
        System.out.println("2. Non-Veg");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            
            case 1:
                System.out.println("--- VEG MENU ---");
                System.out.println("1. Masala Dosa      - Rs.90");
                System.out.println("2. Curd rice        - Rs.80");
                System.out.println("3. Veg Briyani      - Rs.150");
                System.out.println("4. Veg Fried rice   - Rs.120");
                System.out.println("5. Veg Burger       - Rs.80");
                System.out.print("Choose your dish: ");
                dish = sc.nextInt();

                switch (dish) {

                    case 1:
                    {
                        price = 90;
                        System.out.println("Combo items for Dosa:");
                        System.out.println("1. Mint Chutney     - Rs.20");
                        System.out.println("2. Sambar           - Rs.40");
                        System.out.println("3. No need");
                        combos = sc.nextInt();

                        if (combos == 1)
                        	price += 20;
                        else if (combos == 2)
                        	price += 40;
                        
                        System.out.println("conform yoyr order(yes/ no)"); 
                        
                        sc.nextLine();
                      	String order=sc.nextLine();
                      	switch(order) {
                      	case "yes":{
                      		System.out.println("Enter ur name");
                      		String name=sc.nextLine();
                      		System.out.println("Enter ur Address");
                      		String Addres=sc.nextLine();
                 
                      		
                        System.out.println("Pay the amount = Rs." + price);
                        int pay=sc.nextInt();
                        if(price==pay) {
                        	 System.out.println("Your order is placed!");
                        	 System.out.println("+--------------------------+");
                        	 System.out.println("Ordered by:-"+name);
                        	 System.out.println("Delivered Address:-"+Addres);
                        	 System.out.println("+--------------------------+");
                             
                        }else {
                             System.out.println("Pay the correct amount");
                              pay=sc.nextInt();
                              System.out.println("Your order is placed!");
                         	 System.out.println("+--------------------------+");
                         	 System.out.println("Ordered by:-"+name);
                         	 System.out.println("Delivered Address:-"+Addres);
                         	 System.out.println("+--------------------------+");
                             
                        }
                      	}
                      	break;
                      	case "no":{
                      		 System.out.println(" your order was cancelled");
                      		
                      	}
                      	break;
                      	default:
                      		System.out.println("Ivalid order");
                      	
                      	}
                    }
                        break;

                    case 2:
                    {
                        price = 80;
                        System.out.println("Combo items for Curd Rice:");
                        System.out.println("1. Pickle        - Rs.20");
                        System.out.println("2. Potato Fry    - Rs.40");
                        System.out.println("3. No need");
                        combos = sc.nextInt();

                        if (combos == 1) 
                        	price += 20;
                        else if (combos == 2)
                        	price += 40;
                        
                        System.out.println("conform yoyr order(yes/ no)"); 
                        
                        sc.nextLine();
                      	String order=sc.nextLine();
                      	switch(order) {
                      	case "yes":{
                      		System.out.println("Enter ur name");
                      		String name=sc.nextLine();
                      		System.out.println("Enter ur Address");
                      		String Addres=sc.nextLine();
                 
                      		
                        System.out.println("Pay the amount = Rs." + price);
                        int pay=sc.nextInt();
                        if(price==pay) {
                        	 System.out.println("Your order is placed!");
                        	 System.out.println("+--------------------------+");
                        	 System.out.println("Ordered by:-"+name);
                        	 System.out.println("Delivered Address:-"+Addres);
                        	 System.out.println("+--------------------------+");
                             
                        }else {
                             System.out.println("Pay the correct amount");
                             pay=sc.nextInt();
                             System.out.println("Your order is placed!");
                        	 System.out.println("+--------------------------+");
                        	 System.out.println("Ordered by:-"+name);
                        	 System.out.println("Delivered Address:-"+Addres);
                        	 System.out.println("+--------------------------+");
                            
                        }
                      	}
                      	break;
                      	case "no":{
                      		 System.out.println(" your order was cancelled");
                      		
                      	}
                      	break;
                      	default:
                      		System.out.println("Ivalid order");
                      	
                      	}
                    }
                        break;

                    case 3:
                    {
                        price = 150;
                        System.out.println("Combo items for Veg Briyani:");
                        System.out.println("1. Water bottle  - Rs.20");
                        System.out.println("2. Raita         - Rs.40");
                        System.out.println("3. No need");
                        combos = sc.nextInt();

                        if (combos == 1) 
                        	price += 20;
                        else if (combos == 2)
                        	price += 40;
                        
                        System.out.println("conform yoyr order(yes/ no)"); 
                        
                        sc.nextLine();
                      	String order=sc.nextLine();
                      	switch(order) {
                      	case "yes":{
                      		System.out.println("Enter ur name");
                      		String name=sc.nextLine();
                      		System.out.println("Enter ur Address");
                      		String Addres=sc.nextLine();
                 
                      		
                        System.out.println("Pay the amount = Rs." + price);
                        int pay=sc.nextInt();
                        if(price==pay) {
                        	 System.out.println("Your order is placed!");
                        	 System.out.println("+--------------------------+");
                        	 System.out.println("Ordered by:-"+name);
                        	 System.out.println("Delivered Address:-"+Addres);
                        	 System.out.println("+--------------------------+");
                             
                        }else {
                             System.out.println("Pay the correct amount");
                             pay=sc.nextInt();
                             System.out.println("Your order is placed!");
                        	 System.out.println("+--------------------------+");
                        	 System.out.println("Ordered by:-"+name);
                        	 System.out.println("Delivered Address:-"+Addres);
                        	 System.out.println("+--------------------------+");
                            
                        }
                      	}
                      	break;
                      	case "no":{
                      		 System.out.println(" your order was cancelled");
                      		
                      	}
                      	break;
                      	default:
                      		System.out.println("Ivalid order");
                      	
                      	}
                    }
                        break;

                    case 4:
                    {
                        price = 120;
                        System.out.println("Combo items for Veg Fried Rice:");
                        System.out.println("1. Tomato Sauce   - Rs.20");
                        System.out.println("2. Water Bottle   - Rs.40");
                        System.out.println("3. No need");
                        combos = sc.nextInt();

                        if (combos == 1)
                        	price += 20;
                        else if (combos == 2) 
                        	price += 40;
                        
                        System.out.println("conform yoyr order(yes/ no)"); 
                        
                        sc.nextLine();
                      	String order=sc.nextLine();
                      	switch(order) {
                      	case "yes":{
                      		System.out.println("Enter ur name");
                      		String name=sc.nextLine();
                      		System.out.println("Enter ur Address");
                      		String Addres=sc.nextLine();
                 
                      		
                        System.out.println("Pay the amount = Rs." + price);
                        int pay=sc.nextInt();
                        if(price==pay) {
                        	 System.out.println("Your order is placed!");
                        	 System.out.println("+--------------------------+");
                        	 System.out.println("Ordered by:-"+name);
                        	 System.out.println("Delivered Address:-"+Addres);
                        	 System.out.println("+--------------------------+");
                             
                        }else {
                             System.out.println("Pay the correct amount");
                             pay=sc.nextInt();
                             System.out.println("Your order is placed!");
                        	 System.out.println("+--------------------------+");
                        	 System.out.println("Ordered by:-"+name);
                        	 System.out.println("Delivered Address:-"+Addres);
                        	 System.out.println("+--------------------------+");
                            
                        }
                      	}
                      	break;
                      	case "no":{
                      		 System.out.println(" your order was cancelled");
                      		
                      	}
                      	break;
                      	default:
                      		System.out.println("Ivalid order");
                      	
                      	}
                    }
                        break;

                    case 5:
                    {
                        price = 80;
                        System.out.println("Combo items for Veg Burger:");
                        System.out.println("1. Chilly Flakes - Rs.20");
                        System.out.println("2. Magic Sauce   - Rs.40");
                        System.out.println("3. No need");
                        combos= sc.nextInt();

                        if (combos == 1)
                        	price += 20;
                        else if (combos == 2)
                        	price += 40;
                        
                        System.out.println("conform yoyr order(yes/ no)"); 
                        
                        sc.nextLine();
                      	String order=sc.nextLine();
                      	switch(order) {
                      	case "yes":{
                      		System.out.println("Enter ur name");
                      		String name=sc.nextLine();
                      		System.out.println("Enter ur Address");
                      		String Addres=sc.nextLine();
                 
                      		
                        System.out.println("Pay the amount = Rs." + price);
                        int pay=sc.nextInt();
                        if(price==pay) {
                        	 System.out.println("Your order is placed!");
                        	 System.out.println("+--------------------------+");
                        	 System.out.println("Ordered by:-"+name);
                        	 System.out.println("Delivered Address:-"+Addres);
                        	 System.out.println("+--------------------------+");
                             
                        }else {
                             System.out.println("Pay the correct amount");
                             pay=sc.nextInt();
                             System.out.println("Your order is placed!");
                        	 System.out.println("+--------------------------+");
                        	 System.out.println("Ordered by:-"+name);
                        	 System.out.println("Delivered Address:-"+Addres);
                        	 System.out.println("+--------------------------+");
                            
                        }
                      	}
                      	break;
                      	case "no":{
                      		 System.out.println(" your order was cancelled");
                      		
                      	}
                      	break;
                      	default:{
                      		System.out.println("Ivalid order");
                      	}
                      	}
                    }
                        break;

                    default:
                        System.out.println("Invalid Dish!");
                
                }
                break;

            
            case 2:
                System.out.println("--- NON-VEG MENU ---");
                System.out.println("1. Fish Fry         - Rs.180");
                System.out.println("2. Chicken Fry      - Rs.100");
                System.out.println("3. Chicken Briyani  - Rs.250");
                System.out.println("4. Chicken Pizza    - Rs.200");
                System.out.print("Choose your dish: ");
                dish = sc.nextInt();

                switch (dish) {

                    case 1:{
                        price = 180;
                        System.out.println("Combo items for Fish Fry:");
                        System.out.println("1. Lemon Slice   - Rs.20");
                        System.out.println("2. Fried Rice    - Rs.50");
                        System.out.println("3. No need");
                        combos = sc.nextInt();

                        if (combos == 1) 
                        	price += 20;
                        else if (combos == 2)
                        	price += 50;
                        
                        System.out.println("conform yoyr order(yes/ no)"); 
                        sc.nextLine();
                      	String order=sc.nextLine();
                      	
                      	switch(order) {
                      	case "yes":{
                      		System.out.println("Enter ur name");
                      		String name=sc.nextLine();
                      		System.out.println("Enter ur Address");
                      		String Addres=sc.nextLine();
                 
                      		
                        System.out.println("Pay the amount = Rs." + price);
                        int pay=sc.nextInt();
                        if(price==pay) {
                        	 System.out.println("Your order is placed!");
                        	 System.out.println("+--------------------------+");
                        	 System.out.println("Ordered by:-"+name);
                        	 System.out.println("Delivered Address:-"+Addres);
                        	 System.out.println("+--------------------------+");
                        }else {
                             System.out.println("Pay the correct amount");
                             pay=sc.nextInt();
                             System.out.println("Your order is placed!");
                        	 System.out.println("+--------------------------+");
                        	 System.out.println("Ordered by:-"+name);
                        	 System.out.println("Delivered Address:-"+Addres);
                        	 System.out.println("+--------------------------+");
                            
                        }
                      	}
                      	break;
                      	case "no":{
                      		 System.out.println(" your order was cancelled");
                      		
                      	}
                      	break;
                      	default:{
                      		System.out.println("Ivalid order");
                      	}
                      	}
                    }
                        break;

                    case 2:
                    {
                        price = 100;
                        System.out.println("Combo items for Chicken Fry:");
                        System.out.println("1. Lemon Slice   - Rs.20");
                        System.out.println("2. Chicken Soup  - Rs.60");
                        System.out.println("3. No need");
                        combos = sc.nextInt();

                        if (combos == 1) price += 20;
                        else if (combos == 2) price += 60;
                        
                        System.out.println("conform yoyr order(yes/ no)"); 
                        
                        sc.nextLine();
                      	String order=sc.nextLine();
                      	switch(order) {
                      	case "yes":{
                      		System.out.println("Enter ur name");
                      		String name=sc.nextLine();
                      		System.out.println("Enter ur Address");
                      		String Addres=sc.nextLine();
                 
                      		
                        System.out.println("Pay the amount = Rs." + price);
                        int pay=sc.nextInt();
                        if(price==pay) {
                        	 System.out.println("Your order is placed!");
                        	 System.out.println("+--------------------------+");
                        	 System.out.println("Ordered by:-"+name);
                        	 System.out.println("Delivered Address:-"+Addres);
                        	 System.out.println("+--------------------------+");
                             
                        }else {
                             System.out.println("Pay the correct amount");
                             pay=sc.nextInt();
                             System.out.println("Your order is placed!");
                        	 System.out.println("+--------------------------+");
                        	 System.out.println("Ordered by:-"+name);
                        	 System.out.println("Delivered Address:-"+Addres);
                        	 System.out.println("+--------------------------+");
                            
                        }
                      	}
                      	break;
                      	case "no":{
                      		 System.out.println(" your order was cancelled");
                      		
                      	}
                      	break;
                      	default:{
                      		System.out.println("Ivalid order");
                      	}
                      	}
                    }
                        break;

                    case 3:
                    {
                        price = 250;
                        System.out.println("come for Chicken Briyani:");
                        System.out.println("1. Water Bottle  - Rs.20");
                        System.out.println("2. Raita         - Rs.40");
                        System.out.println("3. No need");
                        combos = sc.nextInt();

                        if (combos == 1)
                        	price += 20;
                        else if (combos == 2) 
                        	price += 40;
                        
                        System.out.println("conform yoyr order(yes/ no)");
                        sc.nextLine();
                      	String order=sc.nextLine();
                      	
                      	switch(order) {
                      	case "yes":{
                      		System.out.println("Enter ur name");
                      		String name=sc.nextLine();
                      		System.out.println("Enter ur Address");
                      		String Addres=sc.nextLine();
                 
                      		
                        System.out.println("Pay the amount = Rs." + price);
                        int pay=sc.nextInt();
                        if(price==pay) {
                        	 System.out.println("Your order is placed!");
                        	 System.out.println("+--------------------------+");
                        	 System.out.println("Ordered by:-"+name);
                        	 System.out.println("Delivered Address:-"+Addres);
                        	 System.out.println("+--------------------------+");
                             
                        }else {
                             System.out.println("Pay the correct amount");
                             pay=sc.nextInt();
                             System.out.println("Your order is placed!");
                        	 System.out.println("+--------------------------+");
                        	 System.out.println("Ordered by:-"+name);
                        	 System.out.println("Delivered Address:-"+Addres);
                        	 System.out.println("+--------------------------+");
                            
                        }
                      	}
                      	break;
                      	case "no":{
                      		 System.out.println(" your order was cancelled");
                      		
                      	}
                      	break;
                      	default:
                      		System.out.println("Ivalid order");
                      	
                      	}
                    }
                        break;
                        
                        
                        

                    case 4:
                    {
                        price = 200;
                        System.out.println("Combo items for Chicken Pizza:");
                        System.out.println("1. Toppings         - Rs.20");
                        System.out.println("2. Chilly Flakes    - Rs.40");
                        System.out.println("3. No need");
                        combos = sc.nextInt();

                        
                        if (combos == 1)
                        	price += 20;
                        else if (combos == 2) 
                        	price += 40;
                        
                        
                        System.out.println("conform yoyr order(yes/ no)"); 
                        sc.nextLine();
                      	String order=sc.nextLine();
                      	
                      	
                      	switch(order) {
                      	case "yes":{
                      		System.out.println("Enter ur name");
                      		String name=sc.nextLine();
                      		System.out.println("Enter ur Address");
                      		String Addres=sc.nextLine();
                 
                      		
                        System.out.println("Pay the amount = Rs." + price);
                        int pay=sc.nextInt();
                        if(price==pay) {
                        	 System.out.println("Your order is placed!");
                        	 System.out.println("+--------------------------+");
                        	 System.out.println("Ordered by:-"+name);
                        	 System.out.println("Delivered Address:-"+Addres);
                        	 System.out.println("+--------------------------+");
                             
                        }else {
                             System.out.println("Pay the correct amount");
                             pay=sc.nextInt();
                             System.out.println("Your order is placed!");
                        	 System.out.println("+--------------------------+");
                        	 System.out.println("Ordered by:-"+name);
                        	 System.out.println("Delivered Address:-"+Addres);
                        	 System.out.println("+--------------------------+");
                            
                        }
                      	}
                      	break;
                      	case "no":{
                      		 System.out.println(" your order was cancelled");
                      		
                      	}
                      	break;
                      	default:
                      		System.out.println("Ivalid order");
                      	}
                    }
                        break;
                        

                    default:
                        System.out.println("Invalid Dish!");
                        
                }
                break;

            default:
                System.out.println("Invalid order!");
               
        }


      	sc.close();
    }
}