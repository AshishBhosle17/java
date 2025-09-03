package q4;

import q4.Emp;

class Emp {
	
	double getSal(double sal) {
		return sal;
	}
	double getSal(double sal, int tax) {
		return sal+tax;
	}
}

public class Main {
	public static void main(String[] args) {
		Emp emp = new Emp();
		System.out.println(emp.getSal(10000));
		System.out.println(emp.getSal(10000, 20000));
	}

}
