package helloworld12;

import java.util.Scanner;

public class Buoi9BaiTap8Q3 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập số nguyên: ");
		int n = scanner.nextInt();
		
		if (n < 0) {
			System.out.println("Nhập số nguyên dương");
		} else {
			int tongFor = 0;
			for (int i = 1; i <= n; i += 1) {
				if (i % 2 == 0) {
					tongFor += i;
				}
			}
			System.out.println("Tổng: " + tongFor);
		}
		
		scanner.close();
	}
}
