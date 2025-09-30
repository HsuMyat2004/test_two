package com.jdc.io_stream;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.Date;
import java.util.Scanner;

public class SerializationDemo {
	private static final String FILE = "custom.txt";
	public static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("Enter your operation: ");
		var op = sc.next();

		if (op.equalsIgnoreCase("O")) {
			write();
		} else if (op.equalsIgnoreCase("I")) {
			read();
		} else {
			System.out.println("Invalid choice !!!");
		}
	}

	static void write() {
		try (var out = new ObjectOutputStream(new FileOutputStream(FILE))) {
//			out.writeObject("hello java");
//			out.writeObject(new Date());

			var user1 = new User("Alice", 20);

			out.writeObject(user1);

			System.out.println(user1.toString());

			System.out.println("Success!");
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	static void read() {
		try {

		} catch (Exception e) {
			// TODO: handle exception
		}
	}
}
