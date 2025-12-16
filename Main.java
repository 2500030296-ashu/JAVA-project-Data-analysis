import java.nio.file.*;
import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) {

        // Output file where results will be saved
        String outputFile = "analysis_results.txt";

        try {
            // 1. Read CSV file
            Path path = Paths.get("sample_data.csv");
            List<String> lines = Files.readAllLines(path);

            if (lines.size() <= 1) {
                throw new Exception("CSV file has no data rows.");
            }

            List<Integer> xValues = new ArrayList<>();
            List<Integer> yValues = new ArrayList<>();

            // 2. Parse CSV values
            for (int i = 1; i < lines.size(); i++) { // skip header
                String[] parts = lines.get(i).split(",");

                if (parts.length != 2) {
                    throw new Exception("Invalid CSV format at line " + (i + 1));
                }

                int x = Integer.parseInt(parts[0].trim());
                int y = Integer.parseInt(parts[1].trim());

                xValues.add(x);
                yValues.add(y);
            }

            // 3. Compute sums and means
            int sumX = 0, sumY = 0;
            for (int x : xValues) sumX += x;
            for (int y : yValues) sumY += y;

            double meanX = (double) sumX / xValues.size();
            double meanY = (double) sumY / yValues.size();

            // 4. Filtering values >= 20
            List<Integer> filteredX = new ArrayList<>();
            List<Integer> filteredY = new ArrayList<>();

            for (int x : xValues) if (x >= 20) filteredX.add(x);
            for (int y : yValues) if (y >= 20) filteredY.add(y);

            // 5. Variance calculation
            double varianceSumX = 0, varianceSumY = 0;

            for (int x : xValues) varianceSumX += Math.pow(x - meanX, 2);
            for (int y : yValues) varianceSumY += Math.pow(y - meanY, 2);

            double varianceX = varianceSumX / xValues.size();
            double varianceY = varianceSumY / yValues.size();

            // 6. Covariance
            double covSum = 0;
            for (int i = 0; i < xValues.size(); i++) {
                covSum += (xValues.get(i) - meanX) * (yValues.get(i) - meanY);
            }
            double covariance = covSum / xValues.size();

            // 7. Regression slope (Σx·y / Σx²)
            double sumXY = 0, sumX2 = 0;
            for (int i = 0; i < xValues.size(); i++) {
                sumXY += xValues.get(i) * yValues.get(i);
                sumX2 += xValues.get(i) * xValues.get(i);
            }
            double slope = sumXY / sumX2;

            // 8. Write results to TXT file
            BufferedWriter writer = Files.newBufferedWriter(Paths.get(outputFile));

            writer.write("=== DATA ANALYSIS RESULTS ===\n");
            writer.write("X Values: " + xValues + "\n");
            writer.write("Y Values: " + yValues + "\n\n");

            writer.write("Mean X = " + meanX + "\n");
            writer.write("Mean Y = " + meanY + "\n\n");

            writer.write("Filtered X (>=20): " + filteredX + "\n");
            writer.write("Filtered Y (>=20): " + filteredY + "\n\n");

            writer.write("Population Variance X = " + varianceX + "\n");
            writer.write("Population Variance Y = " + varianceY + "\n\n");

            writer.write("Population Covariance (X,Y) = " + covariance + "\n");
            writer.write("Regression Slope = " + slope + "\n");

            writer.close();

            // 9. Console output
            System.out.println("Analysis completed successfully.");
            System.out.println("Results saved to: " + outputFile);

        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid number found in CSV file.");
        } catch (NoSuchFileException e) {
            System.out.println("Error: CSV file not found.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
