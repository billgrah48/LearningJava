package org.example.references;

// Covers:
// - Writing text to a file
// - Reading text from a file
//
// Uses FileWriter/BufferedWriter for writing, and FileReader/BufferedReader for reading.
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileReference {

    public static void main(String[] args) {

        writeTextToFile();
        readTextFromFile();
    }

    // ============================================================
    // 1. WRITING TEXT TO A FILE
    // ============================================================
    //
    // Common pattern for writing text:
    //
    // try (BufferedWriter writer = new BufferedWriter(new FileWriter("filename.txt"))) {
    //     writer.write("some text");
    // } catch (IOException e) {
    //     // handle error
    // }
    //
    // Explanation:
    // - FileWriter opens a file for writing characters.
    // - BufferedWriter wraps FileWriter to make writing more efficient.
    // - try-with-resources (the parentheses after try) automatically closes the writer.

    public static void writeTextToFile() {

        System.out.println("=== Writing text to a file ===");

        String fileName = "example.txt";

        // try-with-resources: ensures writer is closed automatically.
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {

            writer.write("Hello from FileReference!");
            writer.newLine(); // write a newline
            writer.write("This is the second line.");

            System.out.println("Successfully wrote to " + fileName);

        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file: " + e.getMessage());
        }

        System.out.println();
    }

    // ============================================================
    // 2. READING TEXT FROM A FILE
    // ============================================================
    //
    // Common pattern for reading text line by line:
    //
    // try (BufferedReader reader = new BufferedReader(new FileReader("filename.txt"))) {
    //     String line;
    //     while ((line = reader.readLine()) != null) {
    //         System.out.println(line);
    //     }
    // } catch (IOException e) {
    //     // handle error
    // }
    //
    // Explanation:
    // - FileReader: reads characters from a file.
    // - BufferedReader: wraps FileReader and adds readLine() to get a full line of text.
    // - readLine() returns:
    //   - a line as String if there is more data,
    //   - null when the end of the file is reached.

    public static void readTextFromFile() {

        System.out.println("=== Reading text from a file ===");

        String fileName = "example.txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {

            String line;

            System.out.println("Contents of " + fileName + ":");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("An error occurred while reading the file: " + e.getMessage());
        }

        System.out.println();
    }
}