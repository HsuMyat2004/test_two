package com.jdc.io_stream;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.Scanner;

public class DataService {
	public final static String FILE_SOURCE = "src/main/resources/info/data.txt";

	Scanner sc = new Scanner(System.in);

	void write() {
		// Item - name, price, qty
		System.out.println("How many items do you want to save?");
		int count = Integer.parseInt(sc.nextLine()); // ("10" ==> 10)

		String[] items = new String[count];
		double[] price = new double[count];
		int[] qty = new int[count];

		for (int i = 0; i < count; i++) {
			System.out.printf("Enter name for item %d : ", i + 1);
			items[i] = sc.nextLine();

			System.out.printf("Enter price for %s : ", items[i]);
			price[i] = Double.parseDouble(sc.nextLine());

			System.out.printf("Enter qty for %s : ", items[i]);
			qty[i] = Integer.parseInt(sc.nextLine());
		}

		useWithDataStreams(count, items, price, qty);
	}

	private void useWithPrintWriter(int count, String[] items, double[] price, int[] qty) {
		try (var writer = new PrintWriter(FILE_SOURCE)) {

			for (int i = 0; i < count; i++) {
				writer.printf(" %s %.2f %d%n", items[i], price[i], qty[i]);
			}

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	private void useWithDataStreams(int count, String[] items, double[] price, int[] qty) {
		try (var out = new DataOutputStream(new FileOutputStream(FILE_SOURCE))) {
			out.writeInt(count);

			for (int i = 0; i < count; i++) {
				out.writeUTF(items[i]);
				out.writeDouble(price[i]);
				out.writeInt(qty[i]);
			}
			System.out.println("Data written successfully!");
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	void read() {

		try (var in = new DataInputStream(new FileInputStream(FILE_SOURCE))) {
			int count = in.readInt();

			System.out.println("----- Reading data from file -----");
			for (int i = 0; i < count; i++) {
				var name = in.readUTF();
				var price = in.readDouble();
				var stock = in.readInt();

				System.out.printf("%s \t : %.2f\t %d\n", name, price, stock);
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

	}

}
