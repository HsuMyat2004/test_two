package com.jdc.io_stream;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

public class CharacterStreamDemo {
	public static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		start();
	}

	static void start() {
		System.out.println("===== Character Stream Demo =====");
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

		try (var writer = new FileWriter(fileName,true)) { // true ==> append mode){
			// {1b,2b,3b}
			char[] cArray = msg.toCharArray(); //convert to char array
			
			for (char c : cArray) {
				writer.write(c);
			}
			
			System.out.println("Successfully written to file");
			
			writer.write(System.lineSeparator()); //add new line after writing msg
			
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
		try(var reader = new FileReader(fileName)){ // java is amazing
			int cData = 0;
			while ((cData= reader.read()) >= 0 ) {
				System.out.print((char)cData);
			}
			
		}catch (Exception e) {
			System.err.println("File Not Found");
		}
	}
}
