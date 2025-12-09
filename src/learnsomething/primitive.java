package learnsomething;

public class primitive {

		 public static int intmtd( int value){
			   System.out.println( value+"--- " +"Its an integer");
			 		  return 0;
		 }
		 
		 public static float floatmtd( float value){
			   System.out.println( value+"--- " +"Its an float");
			 		  return 0;
		 }

		 public static double doublemtd ( double value){
			   System.out.println( value+"--- " +"Its an double");
			 		  return 0;
		 }
		 
		 public static char charmtd(char value) {
			 System.out.println(value+"--- "+ "Its a character"); 
			 return 0;
		 }
	 
		 public static boolean booleanmtd( boolean value){
			   System.out.println( value+"--- " +"Its an boolean");
			 		  return true;
		 }

	public static byte bytemtd(byte value) {
		System.out.println(value+"---"+"Its an byte");
		return 0;
	}
		 

	 public static long longmtd(long value) {
		 System.out.println(value+" "+"Its an byte");
		 return 0;
	 }
	  
	 public static short shortmtd(short value) {
		 System.out.println(value+"---"+"Its an short");
		 return 0;
	 }
	   
	 public static String strmtd(String value) {
		System.out.println(value+"---"+"Its a String");
		return "0";
	 }
	 
	 public static void main(String []args) {
		 intmtd(2147483647);
		 floatmtd(12.7f);
		 doublemtd(125555.7d);
		 charmtd('a');
		 booleanmtd(true);
		 bytemtd((byte)127);
		 longmtd(9223372036854775807l);	 
		 shortmtd((short)32767);
		 strmtd("mukesh");

	 }
	 
	
}
