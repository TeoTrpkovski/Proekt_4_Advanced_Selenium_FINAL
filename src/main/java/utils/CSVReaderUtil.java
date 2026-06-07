package utils;

import com.opencsv.CSVReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CSVReaderUtil {

    public static Object[][] getTestData(String filePath) {

        List<Object[]> data = new ArrayList<>();

        try {

            CSVReader reader =
                    new CSVReader(new FileReader(filePath));

            String[] line;

            reader.readNext(); // skip header

            while ((line = reader.readNext()) != null) {

                data.add(line);
            }

            reader.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return data.toArray(new Object[0][]);
    }
}