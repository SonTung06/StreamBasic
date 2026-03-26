package BaiTap1;

import java.io.*;
import java.util.*;

public class BaiTap1 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		System.out.println("số chi hết cho 2: ");
		list.stream().filter(n -> n % 2 == 0).forEach(n -> System.out.println(n));
		System.out.println("Số lớn hơn 5");
		list.stream().filter(n -> n > 5).forEach(n -> System.out.println(n));
		System.out.println("Tổng các phần tử");
		int sum = list.stream().mapToInt(x -> x).sum();
		System.out.println("Tong = " + sum);
		long count = list.stream().filter(x -> x%3==0).count();
		System.out.println("Tổng phần tử chia hết cho 3 là: "+ count);
	}
}
