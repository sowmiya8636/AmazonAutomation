package utils;

import java.io.FileWriter;
import java.io.IOException;

public class CSVWriterUtil {

    public static void writeCSV(String filePath, String name, String price, String rating, String reviews) {
        try (FileWriter writer = new FileWriter(filePath, true)) {
            writer.append(name).append(",")
                    .append(price).append(",")
                    .append(rating).append(",")
                    .append(reviews).append("\n");
            writer.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}