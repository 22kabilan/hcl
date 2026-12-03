import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ProductCsvReader {

    public record Product(int id, String name, String category, double price, int stock) {
    }

    public static List<Product> read(String fileName) throws IOException {
        List<Product> products = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(Path.of(fileName))) {
            String header = reader.readLine();
            System.out.println("  Header: " + header);
            String line;
            int lineNumber = 1;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                String[] parts = line.split(",");
                if (parts.length != 5) {
                    System.out.println("  Skipping line " + lineNumber + " (expected 5 columns): " + line);
                    continue;
                }
                try {
                    products.add(new Product(
                            Integer.parseInt(parts[0].trim()),
                            parts[1].trim(),
                            parts[2].trim(),
                            Double.parseDouble(parts[3].trim()),
                            Integer.parseInt(parts[4].trim())));
                } catch (NumberFormatException e) {
                    System.out.println("  Skipping line " + lineNumber + " (bad number): " + line);
                }
            }
        }
        return products;
    }
}
