import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/** Клас DataFileHandler управляє роботою з файлами даних Double. */
public class DataFileHandler {
    public static Double[] loadArrayFromFile(String filePath) {
        Double[] temporaryArray = new Double[100000];
        int currentIndex = 0;

        try (BufferedReader fileReader = new BufferedReader(new FileReader(filePath))) {
            String currentLine;
            while ((currentLine = fileReader.readLine()) != null) {
                currentLine = currentLine.trim().replaceAll("^\\uFEFF", "");
                if (!currentLine.isEmpty()) {
                    Double parsedValue = Double.valueOf(currentLine);
                    temporaryArray[currentIndex++] = parsedValue;
                }
            }
        } catch (IOException ioException) {
            throw new java.io.UncheckedIOException("Не вдалося прочитати " + filePath, ioException);
        }

        Double[] resultArray = new Double[currentIndex];
        System.arraycopy(temporaryArray, 0, resultArray, 0, currentIndex);
        return resultArray;
    }

    public static void writeArrayToFile(Double[] valueArray, String filePath) {
        try (BufferedWriter fileWriter = new BufferedWriter(new FileWriter(filePath))) {
            for (Double valueElement : valueArray) {
                fileWriter.write(String.valueOf(valueElement));
                fileWriter.newLine();
            }
        } catch (IOException ioException) {
            throw new java.io.UncheckedIOException("Не вдалося записати " + filePath, ioException);
        }
    }
}
