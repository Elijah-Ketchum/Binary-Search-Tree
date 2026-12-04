package classes;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Test {
	
	public static void main(String[] args) {
		
		BST<Student> myBST = new BST<>();
		
		readCSV();
		
		System.out.println("Binary Tree Test");
		System.out.println("Binary Tree Height = " + BST.height());
		System.out.println("Search for 782209");
		System.out.println("Search result: 782209 - " + BST.search("782209").getElement().getName());
		System.out.println(BST.remove("782209"));
		System.out.println("Search for 782209");
		if (BST.search("782209") == null) {
			System.out.println("Search result: 782209 not found");
		} else {
			System.out.println("FUNCTION 'BST.remove(key)' FAILED!");
		}
	}

	public static void readCSV() {
		String filePath = "testdata.csv";
		String lineIn = null;
		String tokens[];
		
		// parse CSV file to put students into array
		try {
			//FileReader reads text files in the default encoding.
			FileReader theFileReader = new FileReader(filePath);
			BufferedReader theBufferedReader = new BufferedReader(theFileReader);
			
			while ((lineIn = theBufferedReader.readLine()) != null) {
				// if "," in csv file, it's a new element
				tokens = lineIn.split(",");
				
				// put student into BST
				BST.insert(tokens[0], tokens[1]);
			}
			theBufferedReader.close();
			
		} catch (FileNotFoundException e) {
			System.out.println("Cannot open file: " + filePath);
			System.exit(-1);
			
		} catch (IOException e) {
			System.out.println("Error while reading file: " + filePath);
			System.exit(-1);
		}
	}
}
