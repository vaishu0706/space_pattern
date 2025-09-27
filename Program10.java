import java.util.*;
class Program10 {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Row:");
		int row = sc.nextInt();

		int num = 65;
		for(int i=1; i<=row; i++) {
			
			for(int sp=1; sp<i; sp++) {
				System.out.print("\t");
			}
			
			int ch = num;	
			for(int j=1; j<=row-i+1; j++) {
				
				int n = row+i+j;
				if(n %2 ==0) {
					System.out.print(ch++ +"\t");
					
				} else {
					System.out.print((char)ch++ + "\t");
				}
			}
		System.out.println();
		num++;
		}
	}
}
