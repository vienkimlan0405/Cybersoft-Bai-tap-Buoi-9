package helloworld12;

import java.util.Scanner;
import java.util.Arrays;

public class Buoi9BaiTapMang2 {
	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
//		BaiTap1(scanner);
//		BaiTap2(scanner);
//		BaiTap3(scanner);
//		BaiTap4(scanner);
//		BaiTap5(scanner);
//		BaiTap6(scanner);
//		BaiTap7(scanner);
//		BaiTap8(scanner);
//		BaiTap9(scanner);
//		BaiTap10(scanner);
//		BaiTap11(scanner);
//		BaiTap12(scanner);
//		BaiTap13(scanner);
//		BaiTap14(scanner);
//		BaiTap15(scanner);
//		BaiTap16(scanner);
//		BaiTap17(scanner);
//		BaiTap18(scanner);
//		BaiTap19(scanner);
		BaiTap20(scanner);
	}

	public static void BaiTap1(Scanner scanner) {
		// Xác định số nguyên lớn nhất
		System.out.println("Nhập số nguyên a: ");
		int a = scanner.nextInt();

		System.out.println("Nhập số nguyên b: ");
		int b = scanner.nextInt();

		int[] arr = { a, b };
		int max = arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] > max) {
				max = arr[i];
			}
		}

		// Xuất kết quả;
		System.out.println("Số nguyên lớn nhất: " + max);
		scanner.close();
	}

	public static void BaiTap2(Scanner scanner) {
		System.out.println("Nhập số nguyên: ");
		int n = scanner.nextInt();

		// Khai báo mảng
		int arr[] = new int[n];
		System.out.println("Nhập " + n + " phần tử số nguyên");
		for (int i = 0; i < n; i++) {
			System.out.println("Phần tử thứ " + (i + 1) + ": ");
			arr[i] = scanner.nextInt();
		}

		// Biến để tính toán
		int sumOdd = 0;
		int countOdd = 0;

		for (int i = 0; i < n; i++) {
			// Kiểm tra số lẻ
			if (arr[i] % 2 != 0) {
				sumOdd += arr[i];
				countOdd++;
			}
		}

		if (countOdd > 0) {
			double trungBinh = (double) sumOdd / countOdd;
			System.out.println("Trung bình cộng các số lẻ: " + trungBinh);
		} else {
			System.out.println("Mảng không có các số lẻ nào");
		}
	}

	public static void BaiTap3(Scanner scanner) {
		System.out.println("Nhập số nguyên: ");
		int n = scanner.nextInt();

		// Khai báo mảng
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

		// Xuất kết quả;
		System.out.println("Số nguyên lớn nhất: " + max);
	}

	public static void BaiTap4(Scanner scanner) {
		System.out.println("Nhập số nguyên: ");
		int n = scanner.nextInt();

		// Khai báo mảng
		int arr[] = new int[n];
		System.out.println("Nhập " + n + " phần tử số nguyên");
		for (int i = 0; i < n; i++) {
			System.out.println("Phần tử thứ " + (i + 1) + ": ");
			arr[i] = scanner.nextInt();
		}

		// Xác định số nguyên nhỏ nhất
		int min = arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] < min) {
				min = arr[i];
				;
			}
		}

		// Xuất kết quả;
		System.out.println("Số nguyên nhỏ nhất: " + min);
	}

	public static void BaiTap5(Scanner scanner) {
		System.out.println("Nhập số nguyên: ");
		int n = scanner.nextInt();

		// Khai báo mảng
		int arr[] = new int[n];
		System.out.println("Nhập " + n + " phần tử số nguyên");
		for (int i = 0; i < n; i++) {
			System.out.println("Phần tử thứ " + (i + 1) + ": ");
			arr[i] = scanner.nextInt();
		}

		// Tính giá trị trung bình
		int sum = 0;
		for (int i = 0; i < n; i++) {
			sum += arr[i];
		}

		double average = (double) sum / n;
		// Xuất kết quả;
		System.out.println("Giá trị trung bình: " + average);
	}

	public static void BaiTap6(Scanner scanner) {
		System.out.println("Nhập số nguyên: ");
		int n = scanner.nextInt();

		// Khai báo mảng
		int arr[] = new int[n];
		System.out.println("Nhập " + n + " phần tử số nguyên");
		for (int i = 0; i < n; i++) {
			System.out.println("Phần tử thứ " + (i + 1) + ": ");
			arr[i] = scanner.nextInt();
		}

		// Đếm số chẵn
		int count = 0;
		for (int i = 0; i < n; i++) {
			if (arr[i] % 2 == 0) {
				count++;
			}
		}

		// Xuất kết quả;
		System.out.println("Số lượng phần tử chẵn trong mảng là: " + count);
	}

	public static void BaiTap7(Scanner scanner) {
		System.out.println("Nhập số nguyên: ");
		int n = scanner.nextInt();

		// Khai báo mảng
		int arr[] = new int[n];
		System.out.println("Nhập " + n + " phần tử số nguyên");
		for (int i = 0; i < n; i++) {
			System.out.println("Phần tử thứ " + (i + 1) + ": ");
			arr[i] = scanner.nextInt();
		}

		// Đếm số dương
		int soDuong = 0;
		for (int i = 0; i < n; i++) {
			if (arr[i] < 0) {
				soDuong++;
			}
		}

		int soAm = 0;
		for (int i = 0; i < n; i++) {
			if (arr[i] < 0) {
				soAm++;
			}
		}

		int soKhong = 0;
		for (int i = 0; i < n; i++) {
			if (arr[i] == 0) {
				soKhong++;
			}
		}

		// Xuất kết quả;
		System.out.println("Số lượng phần tử dương trong mảng là: " + soDuong);
		System.out.println("Số lượng phần tử âm trong mảng là: " + soAm);
		System.out.println("Số lượng phần tử 0 trong mảng là: " + soKhong);
	}

	public static void BaiTap8(Scanner scanner) {
		System.out.println("Nhập số nguyên: ");
		int n = scanner.nextInt();

		// Khai báo mảng
		int arr[] = new int[n];
		System.out.println("Nhập " + n + " phần tử số nguyên");
		for (int i = 0; i < n; i++) {
			System.out.println("Phần tử thứ " + (i + 1) + ": ");
			arr[i] = scanner.nextInt();
		}

		// In phần tử ở vị trí chỉ số chẵn
		System.out.println("Các phần tử ở vị trí chỉ số chẵn");
		for (int i = 0; i < n; i++) {
			if (i % 2 == 0) {
				System.out.println("Vị trí " + i + " có giá trị là: " + arr[i]);
			}
		}
	}

	public static void BaiTap9(Scanner scanner) {
		System.out.println("Nhập số nguyên: ");
		int n = scanner.nextInt();

		// Khai báo mảng
		int arr[] = new int[n];
		System.out.println("Nhập " + n + " phần tử số nguyên");
		for (int i = 0; i < n; i++) {
			System.out.println("Phần tử thứ " + (i + 1) + ": ");
			arr[i] = scanner.nextInt();
		}

		// In phần tử ở vị trí chỉ số chẵn
		System.out.println("Các phần tử ở vị trí chỉ số chẵn");
		for (int i = 0; i < n; i++) {
			if (i % 2 != 0) {
				System.out.println("Vị trí " + i + " có giá trị là: " + arr[i]);
			}
		}
	}

	public static void BaiTap10(Scanner scanner) {
		System.out.println("Nhập số nguyên: ");
		int n = scanner.nextInt();

		// Khai báo mảng
		int arr[] = new int[n];
		System.out.println("Nhập " + n + " phần tử số nguyên");
		for (int i = 0; i < n; i++) {
			System.out.println("Phần tử thứ " + (i + 1) + ": ");
			arr[i] = scanner.nextInt();
		}

		// Tìm phần tử đầu tiên lớn hơn 10
		boolean timThay = false;
		for (int i = 0; i < n; i++) {
			if (arr[i] > 10) {
				System.out.println("Phần tử đầu tiên lớn hơn 10 là: " + arr[i] + " (tại vị trí " + i + ")");
				timThay = true;
				break; // Thoát vòng lặp khi tìm thấy phần tử đầu tiên
			}
		}

		// Thông báo nếu không tìm thấy phần tử
		if (!timThay) {
			System.out.println("Không có phần tử nào trong mảng lớn hơn 10.");
		}
	}

	public static void BaiTap11(Scanner scanner) {
		System.out.println("Nhập số nguyên: ");
		int n = scanner.nextInt();

		// Khai báo mảng
		int arr[] = new int[n];
		System.out.println("Nhập " + n + " phần tử số nguyên");
		for (int i = 0; i < n; i++) {
			System.out.println("Phần tử thứ " + (i + 1) + ": ");
			arr[i] = scanner.nextInt();
		}

		// Nhập giá trị x
		System.out.println("Nhập giá trị x: ");
		int x = scanner.nextInt();

		// Đếm số lần xuất hiện của phần tử x
		int count = 0;
		for (int i = 0; i < n; i++) {
			if (arr[i] == x) {
				count++;
			}
		}

		// Xuất kết quả
		System.out.println("Phần tử " + x + " xuất hiện " + count + " lần trong mảng.");
	}

	public static void BaiTap12(Scanner scanner) {
		System.out.println("Nhập số nguyên: ");
		int n = scanner.nextInt();

		// Khai báo mảng
		int arr[] = new int[n];
		System.out.println("Nhập " + n + " phần tử số nguyên");
		for (int i = 0; i < n; i++) {
			System.out.println("Phần tử thứ " + (i + 1) + ": ");
			arr[i] = scanner.nextInt();
		}

		// Nhập giá trị x
		System.out.println("Nhập giá trị x: ");
		int x = scanner.nextInt();

		// Kiểm tra xem x có trong mảng không
		boolean found = false;
		for (int i = 0; i < n; i++) {
			if (arr[i] == x) {
				found = true;
				break;
			}
		}

		// Xuất kết quả
		if (found) {
			System.out.println("Phần tử " + x + " có trong mảng.");
		} else {
			System.out.println("Phần tử " + x + " không có trong mảng.");
		}
	}

	public static void BaiTap13(Scanner scanner) {
		System.out.println("Nhập số nguyên: ");
		int n = scanner.nextInt();

		// Khai báo mảng
		int arr[] = new int[n];
		System.out.println("Nhập " + n + " phần tử số nguyên");
		for (int i = 0; i < n; i++) {
			System.out.println("Phần tử thứ " + (i + 1) + ": ");
			arr[i] = scanner.nextInt();
		}

		// In mảng bình thưởng
		System.out.println("Mảng vừa nhập: " + Arrays.toString(arr));

		// In mảng theo thứ tự ngược lại
		System.out.println("Mảng theo thứ tự ngược lại: ");
		for (int i = arr.length - 1; i >= 0; i--) {
			System.out.println(arr[i] + " ");
		}
	}

	public static void BaiTap14(Scanner scanner) {
		System.out.println("Nhập số nguyên: ");
		int n = scanner.nextInt();

		// Khai báo mảng
		int arr[] = new int[n];
		System.out.println("Nhập " + n + " phần tử số nguyên");
		for (int i = 0; i < n; i++) {
			System.out.println("Phần tử thứ " + (i + 1) + ": ");
			arr[i] = scanner.nextInt();
		}

		// Tạo mảng mới để sao chép
		int copyArr[] = new int[n];
		for (int i = 0; i < arr.length; i++) {
			copyArr[i] = arr[i];
		}

		// In ra kết quả
		System.out.println("Mảng gốc: " + Arrays.toString(arr));
		System.out.println("Mảng sao chép: " + Arrays.toString(copyArr));
	}

	public static void BaiTap15(Scanner scanner) {
		System.out.println("Nhập số nguyên: ");
		int n = scanner.nextInt();

		// Khai báo mảng
		int arr[] = new int[n];
		System.out.println("Nhập " + n + " phần tử số nguyên");
		for (int i = 0; i < n; i++) {
			System.out.println("Phần tử thứ " + (i + 1) + ": ");
			arr[i] = scanner.nextInt();
		}

		// Thuật toán Bubble Sort
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length - 1 - i; j++) {
				if (arr[j] > arr[j + 1]) {
					// Hoán đổi arr[j] và arr[j + 1]
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
		}

		// In ra kết quả
		System.out.println("Mảng sau khi sắp xếp tăng dần: " + Arrays.toString(arr));
	}

	public static void BaiTap16(Scanner scanner) {
		System.out.println("Nhập số nguyên: ");
		int n = scanner.nextInt();

		// Khai báo mảng
		int arr[] = new int[n];
		System.out.println("Nhập " + n + " phần tử số nguyên");
		for (int i = 0; i < n; i++) {
			System.out.println("Phần tử thứ " + (i + 1) + ": ");
			arr[i] = scanner.nextInt();
		}

		// Thuật toán Bubble Sort
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length - 1 - i; j++) {
				if (arr[j] < arr[j + 1]) {
					// Hoán đổi arr[j] và arr[j + 1]
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
		}

		// In ra kết quả
		System.out.println("Mảng sau khi sắp xếp tăng dần: " + Arrays.toString(arr));
	}

	public static void BaiTap17(Scanner scanner) {
		System.out.println("Nhập số nguyên: ");
		int n = scanner.nextInt();

		// Khai báo mảng
		int arr[] = new int[n];
		System.out.println("Nhập " + n + " phần tử số nguyên");
		for (int i = 0; i < n; i++) {
			System.out.println("Phần tử thứ " + (i + 1) + ": ");
			arr[i] = scanner.nextInt();
		}

		// Tính tổng các phần tử chia hết cho 3
		int sum = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 3 == 0) {
				sum += arr[i];
			}
		}

		// In ra kết quả
		System.out.println("Mảng gốc: " + Arrays.toString(arr));
		System.out.println("Tổng các phần tử chia hết cho 3: " + sum);
	}

	public static void BaiTap18(Scanner scanner) {
		System.out.println("Nhập số nguyên: ");
		int n = scanner.nextInt();

		// Khai báo mảng
		int arr[] = new int[n];
		System.out.println("Nhập " + n + " phần tử số nguyên");
		for (int i = 0; i < n; i++) {
			System.out.println("Phần tử thứ " + (i + 1) + ": ");
			arr[i] = scanner.nextInt();
		}

		// Nhập vị trí k cần xóa
		System.out.println("Nhập vị trí k cần xóa");
		int k = scanner.nextInt();

		// Kiểm tra vị trí hợp lệ
		if (k < 0 || k >= n) {
			System.out.println("Vị trí k không hợp lệ");
		} else {
//			Tạo mảng mới có kích thước n - 1
			int newArr[] = new int[n - 1];
			int index = 0;
			for (int i = 0; i < n; i++) {
				if (i != k) { // bỏ qua phần tử tại vị trí k
					newArr[index] = arr[i];
					index++;
				}
			}

			// In ra kết quả
			System.out.println("Mảng gốc: " + Arrays.toString(arr));
			System.out.println("Mảng sau khi xóa phần tử tại vị trí : " + k + ": " + Arrays.toString(newArr));
		}
	}

	public static void BaiTap19(Scanner scanner) {
		// Nhập mảng 1
		System.out.println("Nhập số phần tử của mảng 1:");
		int n1 = scanner.nextInt();
		int arr1[] = new int[n1];
		System.out.println("Nhập " + n1 + " phần tử cho mảng 1");
		for (int i = 0; i < n1; i++) {
			System.out.println("Phần tử thứ " + (i + 1) + ": ");
			arr1[i] = scanner.nextInt();
		}

		// Nhập mảng 2
		System.out.println("Nhập số phần tử của mảng 2:");
		int n2 = scanner.nextInt();
		int arr2[] = new int[n2];
		System.out.println("Nhập " + n2 + " phần tử cho mảng 2");
		for (int i = 0; i < n2; i++) {
			System.out.println("Phần tử thứ " + (i + 1) + ": ");
			arr2[i] = scanner.nextInt();
		}

		// Tạo mảng mới để gộp
		int merge[] = new int[n1 + n2];

		// Sao chép mảng 1 vào merge
		for (int i = 0; i < n1; i++) {
			merge[i] = arr1[i];
		}

		// Sao chép mảng 1 vào merge (bắt đầu từ vị trí n1)
		for (int i = 0; i < n2; i++) {
			merge[n1 + i] = arr2[i];
		}

		// In ra kết quả
		System.out.println("Mảng 1: " + Arrays.toString(arr1));
		System.out.println("Mảng 2: " + Arrays.toString(arr2));
		System.out.println("Mảng sau khi gộp: " + Arrays.toString(merge));
	}

	public static void BaiTap20(Scanner scanner) {
		System.out.println("Nhập số nguyên: ");
		int n = scanner.nextInt();

		// Khai báo mảng
		int arr[] = new int[n];
		System.out.println("Nhập " + n + " phần tử số nguyên");
		for (int i = 0; i < n; i++) {
			System.out.println("Phần tử thứ " + (i + 1) + ": ");
			arr[i] = scanner.nextInt();
		}

		// Tìm 2 phần tử lớn nhất
		int max1 = Integer.MIN_VALUE; // số lớn nhất
		int max2 = Integer.MIN_VALUE; // số lớn thứ hai

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > max1) {
				max2 = max1; // cập nhật số lớn thứ hai
				max1 = arr[i]; // cập nhật số lớn nhất
			} else if (arr[i] > max2) {
				max2 = arr[i]; // cập nhật số lớn thứ hai
			}
		}

		// In ra kết quả
		System.out.println("Mảng vừa nhập: " + Arrays.toString(arr));
		System.out.println("Hai phần tử có tổng lớn nhất là: " + max1 + " và " + max2);
		System.out.println("Tổng của chúng là: " + (max1 + max2));
	}
}
