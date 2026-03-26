package BaiTap6;

import java.util.stream.*;
import java.util.*;
public class Bai6 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(3, 6, 9, 12, 15, 18, 21, 24);

		list.stream().filter(x -> x % 3 == 0).map(x -> x * 2).sorted((a, b) -> b - a).limit(3)
				.forEach(System.out::println);
	}
}
