package uni;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

/**
 * Class responsible for generating input data files for the project.
 *
 * It generates:
 * - productos.csv
 * - vendedores.csv
 * - one sales file per salesman
 *
 * File formats:
 * productos.csv -> ProductId;ProductName;UnitPrice
 * vendedores.csv -> DocumentType;DocumentNumber;FirstName;LastName
 * ventas_*.csv ->
 *   First line: DocumentType;DocumentNumber
 *   Next lines: ProductId;QuantitySold;
 */
public class GenerateInfoFiles {

    private static final int CC = 1;
    private static final int NIT = 2;

    private static final int MIN_PRICE = 5000;
    private static final int MAX_PRICE = 500000;

    private static final int MIN_QUANTITY = 1;
    private static final int MAX_QUANTITY = 50;

    private static final Random RANDOM = new Random();

    /**
     * Fixed salesmen list (as requested)
     */
    private static final Salesman[] SALESMEN = {
        new Salesman(CC, 97338340L, "Gian Franco", "Robledo"),
        new Salesman(CC, 23894399L, "Harold Sneider", "Alvarez Carrillo"),
        new Salesman(CC, 93656193L, "Marco", "Bobadilla Reyes"),
        new Salesman(CC, 74771378L, "Maria", "Cedeno Portilla"),
        new Salesman(CC, 55641149L, "Robinson", "Montoya")
    };

    private static final String[] PRODUCTS = {
        "Internet Plan 100 Mbps",
        "WiFi Router 6",
        "HD Decoder",
        "TV Plan 150 Channels",
        "Satellite Antenna",
        "HDMI Cable 2m",
        "Internet Plan 200 Mbps",
        "WiFi Extender",
        "IP Security Camera",
        "Business Plan 500 Mbps"
    };

    public static void main(String[] args) {
        System.out.println("=== Test Data Generator ===");

        try {
            createProductsFile(PRODUCTS.length);
            createSalesManInfoFile(SALESMEN.length);

            for (Salesman s : SALESMEN) {
                createSalesMenFile(8, s.getFullName(), s.getId(), s.getDocumentType());
            }

            System.out.println("=== SUCCESS: All files generated correctly ===");

        } catch (Exception e) {
            System.err.println("ERROR: " + e.getMessage());
        }
    }

    /**
     * Generates sales file for a salesman
     */
    public static void createSalesMenFile(int salesCount, String name, long id, int docType) {

        String fileName = "sales_" + sanitizeFileName(name) + "_" + id + ".csv";

        String[] lines = new String[salesCount + 1];

        // First line: salesman identification
        lines[0] = docType + ";" + id;

        for (int i = 1; i <= salesCount; i++) {
            int productId = RANDOM.nextInt(PRODUCTS.length) + 1;
            int quantity = RANDOM.nextInt(MAX_QUANTITY - MIN_QUANTITY + 1) + MIN_QUANTITY;

            // Correct format required by assignment
            lines[i] = productId + ";" + quantity + ";";
        }

        writeFile(fileName, lines);
    }

    /**
     * Generates products file
     */
    public static void createProductsFile(int count) {

        String[] lines = new String[count];

        for (int i = 0; i < count; i++) {
            int id = i + 1;
            int price = MIN_PRICE + RANDOM.nextInt(MAX_PRICE - MIN_PRICE + 1);

            lines[i] = id + ";" + PRODUCTS[i] + ";" + price;
        }

        writeFile("products.csv", lines);
    }

    /**
     * Generates salesmen file
     */
    public static void createSalesManInfoFile(int count) {

        String[] lines = new String[count];

        for (int i = 0; i < count; i++) {
            Salesman s = SALESMEN[i];

            lines[i] = s.getDocumentType() + ";" + s.getId() + ";" + s.getFirstName() + ";" + s.getLastName();
        }

        writeFile("salesmen.csv", lines);
    }

    /**
     * Writes file line by line
     */
    private static void writeFile(String fileName, String[] lines) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {

            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }

            System.out.println("[OK] File created: " + fileName);

        } catch (IOException e) {
            throw new RuntimeException("Error writing file: " + fileName, e);
        }
    }

    /**
     * Sanitizes file name (removes spaces and special characters)
     */
    private static String sanitizeFileName(String name) {
        return name.trim().replaceAll("\\s+", "_").replaceAll("[^a-zA-Z0-9_]", "");
    }

    /**
     * Internal class representing a salesman
     */
    private static class Salesman {
        private final int documentType;
        private final long id;
        private final String firstName;
        private final String lastName;

        public Salesman(int documentType, long id, String firstName, String lastName) {
            this.documentType = documentType;
            this.id = id;
            this.firstName = firstName;
            this.lastName = lastName;
        }

        public int getDocumentType() {
            return documentType;
        }

        public long getId() {
            return id;
        }

        public String getFirstName() {
            return firstName;
        }

        public String getLastName() {
            return lastName;
        }

        public String getFullName() {
            return firstName + " " + lastName;
        }
    }
}