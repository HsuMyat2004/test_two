package com.jdc.io_stream;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class BufferStreamedDemo { // LineOrientedDemo
	public static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("What do you want to do?");
		System.out.println("Type 'O' : Writer with BufferWriter: ");
		System.out.println("Type 'OO' :Writer with PrintWriter: ");
		System.out.println("Type 'I' : Read file content: ");
		var ans = sc.nextLine();

		if (ans.equalsIgnoreCase("O")) {
			writeV1();

		} else if (ans.equalsIgnoreCase("OO")) {
			writeV2();

		} else if (ans.equalsIgnoreCase("I")) {
			read();

		} else {
			System.out.println("Invalid choice! Please 'O', 'OO', 'I'.");
		}

	}


	private static void writeV2() {
		System.out.println("Enter file name to write ");
		var fileName = sc.nextLine();
		
		try (var pw = new PrintWriter(fileName)){
			
			String line = "";
			
			System.out.println("Start typing your content. Type 'E' or 'F' to end the program.");
			
			while((line = sc.nextLine()) != null) {
				if(line.equalsIgnoreCase("E") || line.equalsIgnoreCase("F")) {
					break;
				}
				
				pw.println(line);
			}
			System.out.println("Successfully written to file");
			
		} catch (Exception e) {
			System.err.println("Error : Something is wrong!");
		}

	}

	// write file with bufferedWriter // file ko phet tkk a chain thone
	private static void writeV1() {
		System.out.println("Enter file name to write ");
		var fileName = sc.nextLine();
		try (var bw = new BufferedWriter(new FileWriter(fileName))) {
			String line, ans;

			do {
				System.out.println("Enter a line to write into the file: ");
				line = sc.nextLine();
				bw.write(line);
				bw.newLine();
				System.out.println("Do you want to add another line? :");
				ans = sc.nextLine();
			} while (ans.equalsIgnoreCase("y"));

			System.out.println("Successfully written to a file");

		} catch (Exception e) {
			System.err.println("Error : Something is wrong.");
		}
	}
	

	private static void read() {
		System.out.println("Enter file name to read : ");
		var fileName = sc.nextLine();
		
		String line;
		
		System.out.println("\nReading file content.... ");
		
		try (var br = new BufferedReader(new FileReader(fileName))) {
			
			while((line = br.readLine()) != null) {
				System.out.println(line);
			}
			
			System.out.println("\nEnd of file reading....");
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
			
		}
	}

}
