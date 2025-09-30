package com.jdc.io_stream;

import java.util.Scanner;

public class DataStreamsDemo {

	public static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		var ds = new DataService();
		System.out.println("What do you want to do?");
		System.out.println("Your answer ('O' for write , 'I' for read, 'U' for update)");
		var ans = sc.nextLine();

		if (ans.equalsIgnoreCase("O")) {
			ds.write();

		}  else if (ans.equalsIgnoreCase("I")) {
			ds.read();

		} else {
			System.out.println("Invalid choice! Please 'O', 'U', 'I'.");
		}

	}

}
