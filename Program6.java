import java.util.Scanner;
class Program6 {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Row:");
		int row = sc.nextInt();
		
		int n = row;
		for(int i=1; i<=row; i++) {
			
			int num = n;
			for(int sp=1; sp<i; sp++) {
				System.out.print("\t");
			}
			
			for(int j=1; j<=row-i+1; j++) {
				System.out.print(num-- + "\t");
			}
		System.out.println();
		n--;
		}
	}
}
