package helloworld12;

import java.util.Scanner;

public class Buoi9BaiTap7JavaCore {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
//		BaiTap1(scanner);
//		BaiTap2(scanner);
//		BaiTap3(scanner);
//		BaiTap5(scanner);
		BaiTap6(scanner);
	}
	
	public static void BaiTap1(Scanner scanner) {
		System.out.println("Nhập số nguyên a: ");
		int a = scanner.nextInt();

		System.out.println("Nhập số nguyên b: ");
		int b = scanner.nextInt();
		
		// Tính tổng
		int tong = a + b;
		System.out.println("Tổng 2 số nguyên a và b: " + tong);
		scanner.close();
	}
	
	public static void BaiTap2(Scanner scanner) {
		System.out.println("Nhập chiều dài: ");
		int length = scanner.nextInt();

		System.out.println("Nhập chiều rộng: ");
		int width = scanner.nextInt();
		
		// Tính diện tích
		int area = length + width;
		System.out.println("Diện tích: " + area);
		scanner.close();
	}
	
	public static void BaiTap3(Scanner scanner) {
		System.out.println("Nhập chiều dài: ");
		int a = scanner.nextInt();
		
		// Tính thể tích
		int area = a * a * a;
		System.out.println("Thể tích: " + area);
		scanner.close();
	}
	
	public static void BaiTap5(Scanner scanner) {
		System.out.println("Nhập số nguyên n: ");
		int n = scanner.nextInt();
		
		long tongLoop = 0;
		for (int i = 1; i <= n; i++) {
			tongLoop += i;
		}
		System.out.println("Tổng từ 1 đến n là: " + tongLoop);
		scanner.close();
	}
	
	public static void BaiTap6(Scanner scanner) {
		System.out.println("Nhập số nguyên n: ");
		int n = scanner.nextInt();
		
		if (n % 2 == 0) {
			System.out.println(n + " là số chẵn");
		} else {
			System.out.println(n + " là số lẻ");
		}
		
		scanner.close();
	}
	
	public static void BaiTap7(Scanner scanner) {
		System.out.println("Nhập số nguyên n: ");
		int n = scanner.nextInt();
		
		int arr[] = new int[n];
		System.out.println("Nhập " + n + " phần tử số nguyên");
		for (int i = 0; i < n; i++) {
			System.out.println("Phần tử thứ " + (i + 1) + ": ");
			arr[i] = scanner.nextInt();
		}

		int countEven = 0;
	    int countOdd = 0;

	    for (int x : arr) {
	        if (x % 2 == 0) {
	            countEven++; // Tăng biến đếm chẵn
	        } else {
	            countOdd++;  // Tăng biến đếm lẻ
	    }

	    System.out.println("Kết quả:");
	    System.out.println("Số lượng số chẵn: " + countEven);
	    System.out.println("Số lượng số lẻ: " + countOdd);
		
		scanner.close();
	}
}
