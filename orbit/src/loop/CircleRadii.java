package loop;

import java.util.Scanner;

public class CircleRadii {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Start: ");
		int start = sc.nextInt();
		
		System.out.println("Stop: ");
		int stop = sc.nextInt();
		
		for(int i = start; i <= stop; i++) {
			if(i < stop) {
				System.out.print(start++ + ",");
			} else {
				System.out.print(start++);
			}
		}
		
		System.out.println();
		
	}

}
