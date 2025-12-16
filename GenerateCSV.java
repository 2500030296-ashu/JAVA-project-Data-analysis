import java.io.FileWriter;
import java.util.Random;

public class GenerateCSV {
    public static void main(String[] args) {

        try {
            FileWriter writer = new FileWriter("sample_data.csv");
            Random random = new Random();

            // Write CSV header
            writer.write("x,y\n");

            // Generate 500 rows
            for (int i = 1; i <= 500; i++) {
                int x = random.nextInt(99) + 1; // 1 to 99
                int y = random.nextInt(99) + 1; // 1 to 99

                writer.write(x + "," + y + "\n");
            }

            writer.close();
            System.out.println("CSV file created successfully with 500 samples.");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
