package learnsomething;

public class basic {
	
 public static int  add(int a, int b) {
System.out.println("addition method");
return a+b;
}
 

 public static int sub(int a,int b, int c) {
	 System.out.println("substarction method");
	 return a*b-c;
 }
 

 public static int multiple(int x,int y,int z) {
	 System.out.println("Multiplication method");
	 return x*y*z;
 }
 
 
 public static double divide(double a ,double b) {
	 if(b==0) {
	System.out.println("not possible");
	return 0; 
	 }else {
	 System.out.println("Division method");
	 return a/b;
	 }
	
 }

	 public static int modules(int a, int b) {
		 System.out.println("modules method");
		 return a%b;
		 
	 }
	 

 public static void main (String []args) {
	 int result= add(10,20);
	 System.out.println(result); 
	   
	 int substract=sub(10,20,30);
	 System.out.println(substract);
	 
	 int multi= multiple(10,20,30);
	 System.out.println(multi);
	   
	 double div = divide(376,5);
	 System.out.println( div);
	  
	 int mod= modules(1,3);
	 System.out.println(mod);
	 
	
	 }
}

