package BaiTap2;

import java.util.*;
import java.util.stream.*;

public class BaiTap2 {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Hoang","Tung","Khanh");
		Stream<String> fromList = list.stream();
		fromList.forEach(n -> System.out.print(n+ "  "));
		System.out.println();
		String[] names = {"Stung", "NHoang", "AnAn"};
		Arrays.stream(names).forEach(n -> System.out.print(n+ "  "));
		System.out.println();
		Stream<Integer> stream = Stream.of(36,67,89,28);
		stream.forEach(n -> System.out.print(n+ "  "));
		System.out.println();
		System.out.println("Tạo số từ 1-20");
		IntStream.range(1, 21).filter(x -> x%2!=0).forEach(x->System.out.print(x+"  "));
	}
}
