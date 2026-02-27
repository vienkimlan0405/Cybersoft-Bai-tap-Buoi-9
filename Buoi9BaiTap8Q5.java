package helloworld12;

import java.util.Scanner;

public class Buoi9BaiTap8Q5 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập số nguyên: ");
		int n = scanner.nextInt();
		
		//Khai báo mảng
		int arr[] = new int[n];
		System.out.println("Nhập " + n + " phần tử số nguyên");
		for (int i = 0; i < n; i++) {
			System.out.println("Phần tử thứ " + (i + 1) + ": ");
			arr[i] = scanner.nextInt();
		}		
		 
		// Xác định số nguyên lớn nhất
		int max = arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] > max) {
				max = arr[i];
			}
		}
		
		// Xác định số nguyên nhỏ nhất
		int min = arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] < min) {
				min = arr[i];;
			}
		}
				
		// Xuất kết quả;
		System.out.println("Số nguyên lớn nhất: " + max);
		System.out.println("Số nguyên nhỏ nhất: " + min);
		
		scanner.close();
	}
}
