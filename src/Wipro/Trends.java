package Wipro;

public class Trends extends Overriding {

	public void details(String name) {
		System.out.println("student name"+name);
	}
	public void details(int rollno) {
		System.out.println("student rolln;"+rollno);
	}
	public void details(String DOB,long l) {
		System.out.println("student DOB"+DOB);
		System.out.println("student age"+l);
	}
	public void details(Long mobile) {
		System.out.println("student mobile"+mobile);
	}
	public void detailS(String city) {
		System.out.println("student city"+city);
	}	

	@Override
		
		public void m2() {
			System.out.println("method 3");
	}
	public static void main(String[]args) {
		Trends c=new Trends();
		c. details("praveena");
		c.details(123);
		c.details("1-May-1993",30);
		c.details(7402234687l);
		c.details("hosur");
		c.m1();
		c.m2();
	}
	private void m1() {
		// TODO Auto-generated method stub
		
	}
	
		
		
	}
	
		
	
	
		
	

