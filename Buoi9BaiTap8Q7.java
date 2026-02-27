package helloworld12;

import java.util.Scanner;
import java.util.Arrays;

public class Buoi9BaiTap8Q7 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập số nguyên: ");
		int n = scanner.nextInt();
		
		//Khai báo mảng
		int arr[] = new int[n];
		System.out.println("Nhập " + n + " phần tử số nguyên");
		for (int i = 0; i < arr.length; i++) {
			System.out.println("Phần tử thứ " + (i + 1) + ": ");
			arr[i] = scanner.nextInt();
		}
		
		System.out.println(Arrays.toString(arr));
		
		scanner.close();
	}
}
