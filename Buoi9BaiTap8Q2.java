package helloworld12;

import java.util.Scanner;

public class Buoi9BaiTap8Q2 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập số nguyên: ");
		int soNguyen = scanner.nextInt();
		
		if (soNguyen < 1 || soNguyen > 10) {
			System.out.println("Nhập từ 1 đến 10");
		} else {
			// Mảng đọc số
			String[] docSo = {"Một", "Hai", "Ba", "Bốn", "Năm", "Sáu", "Bảy", "Tám", "Chín", "Mười"};
			
			// Đọc số
			String outPut = docSo[soNguyen - 1];
			System.out.println("Chuyển thành chữ: " + outPut);
		}
		
		scanner.close();
	}
}
