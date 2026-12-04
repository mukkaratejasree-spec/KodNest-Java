package filehandling;

import java.io.*;

public class file1 {
    public static void main(String[] args) throws IOException {
        // Point to two distinct files (source and destination) inside C:\FileHandling
        String path1 = "C:\\FileHandling\\input.txt";
        String path2 = "C:\\FileHandling\\output.txt";

        FileInputStream fis = new FileInputStream(path1);
        FileOutputStream fos = new FileOutputStream(path2);

        int data;
        while ((data = fis.read()) != -1) {
            fos.write(data);
        }

        System.out.println("Succesfull.....");
        fis.close();
        fos.close();
    }
}
