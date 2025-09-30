package com.jdc.file_object;

import java.io.File;
import java.io.IOException;

public class AboutFileDemo {
	public static void main(String[] args) throws IOException {

		absolute_path();
		// relative_path();
		System.out.println("File is created!");
	}

	static void relative_path() throws IOException {
		// directory ==> folder or package
		// build a file in current folder or current project
		// at root level (below project name)
		File file = new File("./test.txt"); // just only object
		file.createNewFile();
	}

	static void absolute_path() throws IOException {
		// exact address to build a file
		File file = new File("C:/Users/USER/OneDrive/Desktop/b14-IO/absolute.txt"); // just only object
		file.createNewFile();
		
		var parent = "C:/Users/USER/OneDrive/Desktop/b14-IO/";
		File file1 = new File(parent, "file1.txt");
		file1.createNewFile();
		
	}
}
