package conditionalstatements;

import java.util.Scanner;

public class MenuApplications {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("-------------FOOD MENU------------");
		System.out.println(" Chicken 65 ");
		System.out.println(" Panner ");
		System.out.println(" Noodels ");
		System.out.println(" Roti ");
		System.out.println(" Fried Rice ");
		System.out.println(" Enter a Food options: ");
		
		   int options = sc.nextInt();
	    switch(options){
	      
	    case 1:   	
	    	System.out.println(" Your Chicken 65 order placed successfully: ");
	    	break;
	    case 2 :
	    	System.out.println(" Your Panner order placed successfully: ");
	    	break;
	    case 3:
	    	System.out.println(" Your Noodles order placed successfully: ");
	    	break;
	    case 4:
	    	System.out.println(" Your Roti order placed successfully: ");
	    	break;
	    case 5:
	    	System.out.println(" Your Fried Rice order placed successfully: ");
	    	break;
	    default:
	    	System.out.println(" Invalid  Food items ");
	    	
	    }
	    sc.close();
		
	}

}
