package helloworld12;

import java.util.Scanner;

public class Buoi9BaiTap8Q1 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập số nguyên: ");
		long soNguyen = scanner.nextLong();
		
		if (soNguyen >= 0) {
			System.out.println("Đây là số nguyên dương");
		} else {
			System.out.println("Đây là số nguyên âm");
		}
		
		if (soNguyen % 2 == 0) {
			System.out.println("Số chẵn");
		} else {
			System.out.println("Số lẻ");
		}
		
		if (isPrime(soNguyen)) {
			System.out.println("Số nguyên tố");
		} else {
			System.out.println("Không phải số nguyên tố");
		}
		
		scanner.close();
	}
	
	public static boolean isPrime(long soNguyen) {
		if (soNguyen < 2) {
			return false;
		}
		for (int i = 2; i <= Math.sqrt(soNguyen); i++) {
			if (soNguyen % i == 0) {
				return false;
			}
		}
		return true;
	}
}
