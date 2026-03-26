package BaiTap3;

import java.util.*;
import java.util.stream.*;

public class BaiTap3 {
	public static void main(String[] args) {
		List<String> names = Arrays.asList("An", "Binh", "Cuong", "Dung", "Anh", "Binh");
		names.stream().filter( x -> x.startsWith("A")).map(x -> x.toUpperCase()).sorted().distinct().limit(5).forEach(x-> System.out.println(x));

	}

}
