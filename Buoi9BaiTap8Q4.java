package helloworld12;

import java.util.Scanner;

public class Buoi9BaiTap8Q4 {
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
		
		// Tính giá trị trung bình
		int sum =0;
		for (int i = 0; i < n; i++) {
			sum += arr[i];
		}
		
		double average = (double) sum / n;
		System.out.println("Giá trị trung bình: " + average);
		
		scanner.close();
	}
}
