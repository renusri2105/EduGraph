package utils;

import java.io.*;

public class FileHandler {

    // Write Data To File
    public static void writeFile(String fileName,
                                 String data) {

        try {

            FileWriter writer =
                    new FileWriter(fileName, true);

            writer.write(data + "\n");

            writer.close();

            System.out.println(
                    "Data Written Successfully");

        } catch (IOException e) {

            System.out.println(
                    "Error Writing File");

            e.printStackTrace();
        }
    }

    // Read Data From File
    public static void readFile(String fileName) {

        try {

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader(fileName));

            String line;

            while ((line = reader.readLine())
                    != null) {

                System.out.println(line);
            }

            reader.close();

        } catch (IOException e) {

            System.out.println(
                    "Error Reading File");

            e.printStackTrace();
        }
    }

    // Clear File Content
    public static void clearFile(String fileName) {

        try {

            FileWriter writer =
                    new FileWriter(fileName);

            writer.write("");

            writer.close();

            System.out.println(
                    "File Cleared Successfully");

        } catch (IOException e) {

            System.out.println(
                    "Error Clearing File");

            e.printStackTrace();
        }
    }
}