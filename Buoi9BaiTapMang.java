package helloworld12;
import java.util.*;

public class Buoi9BaiTapMang {
	public static void main(String[] args) {
        // Bạn có thể viết code test các hàm tại đây
        int[] arr = {1, 5, 2, 9, 3, 2, 8};
        System.out.println("Tổng mảng: " + sumArray(arr));
    }

    // --- MỨC ĐỘ CƠ BẢN --- [cite: 1]

    // 1. Tính tổng các phần tử trong mảng [cite: 2, 3]
    public static int sumArray(int[] arr) {
        int sum = 0;
        for (int x : arr) sum += x;
        return sum;
    }

    // 2. Tìm giá trị lớn nhất [cite: 4, 5]
    public static int maxValue(int[] arr) {
        int max = arr[0];
        for (int x : arr) if (x > max) max = x;
        return max;
    }

    // 3. Tìm giá trị nhỏ nhất [cite: 6, 7]
    public static int minValue(int[] arr) {
        int min = arr[0];
        for (int x : arr) if (x < min) min = x;
        return min;
    }

    // 4. Đếm số chẵn và số lẻ [cite: 8, 9]
    public static void countEvenOdd(int[] arr) {
        int even = 0, odd = 0;
        for (int x : arr) {
            if (x % 2 == 0) even++;
            else odd++;
        }
        System.out.println("Chẵn: " + even + ", Lẻ: " + odd);
    }

    // 5. Đảo ngược mảng [cite: 10, 11]
    public static void reverseArray(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    // 6. Kiểm tra phần tử tồn tại [cite: 12, 13]
    public static boolean isExist(int[] arr, int x) {
        for (int val : arr) if (val == x) return true;
        return false;
    }

    // 7. Tính trung bình cộng [cite: 14, 15]
    public static double average(int[] arr) {
        if (arr.length == 0) return 0;
        return (double) sumArray(arr) / arr.length;
    }

    // 8. Đếm số lần xuất hiện [cite: 16, 17]
    public static int countOccurrences(int[] arr, int x) {
        int count = 0;
        for (int val : arr) if (val == x) count++;
        return count;
    }

    // 9. Nối hai mảng [cite: 18, 19]
    public static int[] mergeArrays(int[] a, int[] b) {
        int[] result = new int[a.length + b.length];
        System.arraycopy(a, 0, result, 0, a.length);
        System.arraycopy(b, 0, result, a.length, b.length);
        return result;
    }

    // 10. Sắp xếp mảng tăng dần (Bubble Sort) [cite: 20, 21]
    public static void sortAscending(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // --- MỨC ĐỘ TRUNG BÌNH --- [cite: 22]

    // 11. Xóa phần tử khỏi mảng [cite: 23, 24]
    public static int[] removeElement(int[] arr, int x) {
        int count = countOccurrences(arr, x);
        if (count == 0) return arr;
        int[] result = new int[arr.length - count];
        int index = 0;
        for (int val : arr) {
            if (val != x) result[index++] = val;
        }
        return result;
    }

    // 12. Thêm phần tử vào vị trí bất kỳ [cite: 25, 26]
    public static int[] insertElement(int[] arr, int pos, int value) {
        if (pos < 0 || pos > arr.length) return arr;
        int[] result = new int[arr.length + 1];
        for (int i = 0, j = 0; i < result.length; i++) {
            if (i == pos) result[i] = value;
            else result[i] = arr[j++];
        }
        return result;
    }

    // 13. Tìm và in số nguyên tố [cite: 27, 28, 29]
    public static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void printPrimeNumbers(int[] arr) {
        System.out.print("Các số nguyên tố: ");
        for (int x : arr) if (isPrime(x)) System.out.print(x + " ");
        System.out.println();
    }

    // 14. Tìm phần tử xuất hiện nhiều nhất [cite: 30, 31]
    public static int mostFrequentElement(int[] arr) {
        int maxCount = 0, res = arr[0];
        for (int i = 0; i < arr.length; i++) {
            int count = 0;
            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) count++;
            }
            if (count > maxCount) {
                maxCount = count;
                res = arr[i];
            }
        }
        return res;
    }

    // 15. Tách mảng chẵn lẻ [cite: 32, 33]
    public static void splitEvenOdd(int[] arr) {
        List<Integer> even = new ArrayList<>();
        List<Integer> odd = new ArrayList<>();
        for (int x : arr) {
            if (x % 2 == 0) even.add(x);
            else odd.add(x);
        }
        System.out.println("Mảng chẵn: " + even);
        System.out.println("Mảng lẻ: " + odd);
    }

    // --- MỨC ĐỘ NÂNG CAO --- [cite: 34]

    // 16. Xoay mảng sang phải k lần [cite: 35, 36]
    public static void rotateRight(int[] arr, int k) {
        int n = arr.length;
        k %= n;
        reverse(arr, 0, n - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
    }
    private static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++; end--;
        }
    }

    // 17. Kiểm tra mảng đối xứng [cite: 37, 38]
    public static boolean isSymmetric(int[] arr) {
        for (int i = 0; i < arr.length / 2; i++) {
            if (arr[i] != arr[arr.length - 1 - i]) return false;
        }
        return true;
    }

    // 18. Gộp, sắp xếp và loại trùng [cite: 39, 40]
    public static Integer[] mergeUnique(int[] a, int[] b) {
        Set<Integer> set = new TreeSet<>();
        for (int x : a) set.add(x);
        for (int x : b) set.add(x);
        return set.toArray(new Integer[0]);
    }

    // 19. Dãy con có tổng lớn nhất (Kadane) [cite: 41, 42]
    public static int maxSubArraySum(int[] arr) {
        int maxSoFar = arr[0], currentMax = arr[0];
        for (int i = 1; i < arr.length; i++) {
            currentMax = Math.max(arr[i], currentMax + arr[i]);
            maxSoFar = Math.max(maxSoFar, currentMax);
        }
        return maxSoFar;
    }

    // 20. Ma trận 2 chiều [cite: 43, 44]
    public static int sumMatrix(int[][] m) { // [cite: 45]
        int sum = 0;
        for (int[] row : m) for (int x : row) sum += x;
        return sum;
    }

    public static int sumMainDiagonal(int[][] m) { // [cite: 46]
        int sum = 0;
        for (int i = 0; i < Math.min(m.length, m[0].length); i++) sum += m[i][i];
        return sum;
    }

    public static int findMaxInMatrix(int[][] m) { // [cite: 47]
        int max = m[0][0];
        for (int[] row : m) for (int x : row) if (x > max) max = x;
        return max;
    }
}
