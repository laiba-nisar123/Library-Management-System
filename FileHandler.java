/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Laiba Nisar
 */
import java.io.*;
import java.util.*;

public class FileHandler {
    private final String filePath = "books_backup.txt";

    // 1. DATA SAVE (C in CRUD)
    // Jab bhi database mein book add ho, isse call karein backup ke liye
    public void saveBookToFile(String title, String author, String isbn) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, true))) {
            bw.write(title + "," + author + "," + isbn);
            bw.newLine();
            System.out.println("Backup successful!");
        } catch (IOException e) {
            System.out.println("File handling error: " + e.getMessage());
        }
    }

    // 2. DATA READ (R in CRUD)
    // Files se saara data nikal kar console ya list mein dikhane ke liye
    public void readBooksFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            System.out.println("--- Books Backup Data ---");
            while ((line = br.readLine()) != null) {
                String[] details = line.split(",");
                System.out.println("Title: " + details[0] + " | ISBN: " + details[2]);
            }
        } catch (IOException e) {
            System.out.println("Could not read file: " + e.getMessage());
        }
    }

    // 3. DATA DELETE (D in CRUD)
    // ISBN ke zariye line delete karna
    public void deleteBookFromFile(String isbn) {
        File inputFile = new File(filePath);
        File tempFile = new File("temp.txt");

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
             BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile))) {
            
            String currentLine;
            while ((currentLine = br.readLine()) != null) {
                // Agar line mein ISBN nahi hai toh temp file mein likho
                if (!currentLine.contains(isbn)) {
                    bw.write(currentLine);
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        // Purani file delete kar ke temp ko rename karein
        inputFile.delete();
        tempFile.renameTo(inputFile);
    }
}