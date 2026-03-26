package BaiTap5;

import java.util.stream.*;
import java.util.*;

public class Bai5 {
	public static void main(String[] args) {
		List<Student> list = new ArrayList<>();
		list.add(new Student("An", 20, 8.5));
		list.add(new Student("Binh", 21, 6.5));
		list.add(new Student("Cuong", 22, 7.5));
		list.add(new Student("Dung", 20, 9.0));

		System.out.println("Score > 7:");
		list.stream().filter(s -> s.getScore() > 7).forEach(s -> System.out.println(s.getName()));

		System.out.println("Danh sách giảm dần:");
		list.stream().sorted((a, b) -> Double.compare(b.getScore(), a.getScore()))
				.forEach(s -> System.out.println(s.getName() + " - " + s.getScore()));

		List<String> names = list.stream().map(Student::getName).collect(Collectors.toList());
		System.out.println("Names: " + names);

		double avg = list.stream().mapToDouble(Student::getScore).average().getAsDouble();
		System.out.println("Average = " + avg);

		Student top = list.stream().max(Comparator.comparing(Student::getScore)).get();
		System.out.println("Top student: " + top.getName() + " - " + top.getScore());
	}
}
