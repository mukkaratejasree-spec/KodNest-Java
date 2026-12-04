package filehandling;

import java.io.*;

public class filereaderwriter {
    public static void main(String[] args) {
        String path1 = "C:\\FileHandling\\input.txt";
        String path2 = "C:\\FileHandling\\output.txt";
        FileReader fr = null;
        FileWriter fw = null;

        try {
            fr = new FileReader(path1);
            fw = new FileWriter(path2);

            int data;
            while ((data = fr.read()) != -1) {
                fw.write(data);
            }
            System.out.println("Successfull File Reader and Writer");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (fr != null) {
                    fr.close();
                }
                if (fw != null) {
                    fw.close();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
