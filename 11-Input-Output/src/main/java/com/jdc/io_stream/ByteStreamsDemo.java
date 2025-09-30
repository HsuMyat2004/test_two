package com.jdc.io_stream;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.Scanner;

public class ByteStreamsDemo {
	public static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		start();
	}

	static void start() {
		System.out.println("===== Byte Stream Demo =====");
		System.out.println("Choose your operation : ");
		System.out.println("O : write data to file.");
		System.out.println("I : read data from file.");
		System.out.println("Your choice (O/I) : ");

		String ans = sc.nextLine();

		if (ans.equalsIgnoreCase("O")) {
			write();
		} else if (ans.equalsIgnoreCase("I")) {
			read();
		} else {
			System.out.println("Invalid choice. Please enter 'O' or 'I'.");
		}

	}

	// writing bytes to file
	static void write() {
		System.out.println("Enter the file name to write for byte data : ");
		var fileName = sc.nextLine();// "/info/byte.txt"
		

		System.out.println("Enter your message to write into the file.");
		var msg = sc.nextLine(); // Java is amazing

		try (var fout = new FileOutputStream(fileName, true)) { // true ==> append mode){
			// {1b,2b,3b}
			byte[] arr = msg.getBytes(); // convert string byte array to write into the file

			for (byte b : arr) {
				fout.write(b); // write each byte
			}

			System.out.println("Successfully written to file");
			
		} catch (FileNotFoundException e) {
			System.err.println("File Not Found!");
		} catch (Exception e) {
			System.out.println("Error : Something is wrong!");
		}

	}

	static void read() {
		System.out.println("Enter the file name to read: ");
		var fileName = sc.nextLine();
		//char , byte ==> read ==> while
		try(var fin = new FileInputStream(fileName)){ // java is amazing
			int byteData = 0;
			
			System.out.println("\n-------- File Content ---------------");
			while((byteData = fin.read()) >= 0) {
				System.out.print((char)byteData);
			}
			
			
			
		}catch (Exception e) {
			System.err.println("File Not Found");
		}
	}
}
