import java.util.*;

public class Main {
	static class Person {
		int age;
		String name;

		Person(int age, String name) {
			this.age = age;
			this.name = name;
		}
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int t = sc.nextInt();
		Person[] arr = new Person[t];

		for (int i = 0; i < arr.length; i++) {

			Person person = new Person(sc.nextInt(), sc.next());
			arr[i] = person;
		}

		Arrays.sort(arr, (o1, o2) -> {
			return Integer.compare(o1.age, o2.age);
		});

		for (int i = 0; i < t; i++) {
			Person person = arr[i];
			System.out.println(person.age + " " + person.name);
		}

	}
}