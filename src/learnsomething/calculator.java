package learnsomething;
 import java.util.Scanner;
public class calculator {
	public static void main(String[] args) {
System.out.println("Basic calculator");
 Scanner sc= new Scanner(System.in);
 System.out.println("enter the number 1");
 int a = sc.nextInt();
 System.out.println("enter number 2");
 int b = sc.nextInt();
 System.out.println("select the operation you need");
 System.out.println("Enter 1 for Addition");
 System.out.println("Enter 2 for Substraction");
 System.out.println("Enter 3 for Multiplication");
 System.out.println("Enter 4 for Division");
 int number = sc.nextInt();
 switch(number) {
 case 1:
 {
	 int res =a+b;
	 System.out.println("Additioned value"+res);
 }
 break;
 
 case 2:
 {

	 int res =a-b;
	 System.out.println("Substracted value"+res);

 }
 break;
 
 case 3:
 {

	 int res =a*b;
	 System.out.println("Multiplyed value"+res);
	 
 }
 break;
 
 case 4:
 {
	 if(b!=0) {
	 double res=(double)a/b;
	 System.out.println("Divided value"+res);
	 }
	 else{
		 System.out.println("not possible");
		 
	 }
 }
 break;
  
 default:
	 System.out.println("You selected wrong operation");
 
	}
 sc.close();

}

}