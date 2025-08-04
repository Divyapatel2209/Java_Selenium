package pac1;

public class Ex4 {
	public static void main(String[]args) {
   person p1 = new person();
     p1.setfname("divya");
     p1.setlname("patel");
     p1.setgender('f');
     p1.setphoneno(9552);
     
     System.out.println("the name of the person is"+p1.getfname());
     System.out.println("the name of the person is"+p1.getlname());
     System.out.println("the name of the person is"+p1.getgender());
     System.out.println("the name of the person is"+p1.getphoneno());
 
	}
}
