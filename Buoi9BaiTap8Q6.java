package helloworld12;

import java.util.Scanner;

public class Buoi9BaiTap8Q6 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập chiều rộng hình vuông: ");
		int chieuRong = scanner.nextInt();
		
		int dienTich = chieuRong * chieuRong;
		int chuVi = chieuRong * 4;
		
		System.out.println("Diện tích hình vuông: " + dienTich);
		System.out.println("Chu vi hình vuông: " + chuVi);
		
		scanner.close();
	}
}
