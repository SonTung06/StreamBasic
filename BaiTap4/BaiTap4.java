package BaiTap4;

import java.util.stream.*;
import java.util.*;

public class BaiTap4 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(10, 20, 30, 40, 50);
		int tong = list.stream().reduce(0, (a, b) -> a + b);
		System.out.println(tong);
		Optional<Integer> max = list.stream().max(Integer::compareTo);
		System.out.println(max);
		boolean check = list.stream().anyMatch(n -> n > 45);
		System.out.println(check);
		boolean check2 = list.stream().allMatch(n -> n > 5);
		System.out.println(check2);
		List<Integer> newList = list.stream().map(x -> x * 2).collect(Collectors.toList());
		System.out.println("New List: " + newList);

	}

}
