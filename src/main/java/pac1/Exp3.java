package pac1;

public class Exp3  {
	
	public static void main(String []args) {
		
		person p1 = new person();
         p1.setfname("divya");
		p1.setlname("patel");
		p1.setgender('f');
		
		System.out.println("the first name of the person is"+ p1.fname);
		System.out.println("the last name of the person is"+ p1.lname);
		System.out.println("the gender of the person is"+ p1.gender);
	}

}

