import java.util.*;
class Program3 {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Row:");
		int row = sc.nextInt();

		int num = row;
		for(int i=1; i<=row; i++) {
			
			int ch = num+64;
			for(int sp=1; sp<=row-i; sp++) {
				System.out.print("\t");
			}
		
			for(int j=1; j<=i; j++) {
				System.out.print((char)ch++ + "\t");
			}
		System.out.println();
		num--;
		}
	}
}
