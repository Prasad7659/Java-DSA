package Recursion;

public class PrintBoth {

	public static void main(String[] args) {
		Print(5);
	}
	
	static void Print(int n) {
		if(n==0) {
			return;
		}
		System.out.print(n + " ");
		Print(n-1);
		System.out.print(n + " ");
	}

}
