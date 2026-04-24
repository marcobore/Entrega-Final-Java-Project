package uni;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class GenerateInfoFiles {

    public static void main(String[] args) {
        try {
            System.out.println("=== Generating input files ===");

            generateProducts();
            generateSalesmen();
            generateSales();

            System.out.println("=== SUCCESS: Files generated correctly ===");

        } catch (Exception e) {
            System.err.println("ERROR: " + e.getMessage());
        }
    }

    private static void generateProducts() throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter("products.csv"));

        writer.write("1;Internet Plan 100 Mbps;158626.00\n");
        writer.write("2;WiFi Router 6;399541.00\n");
        writer.write("3;HD Decoder;311060.00\n");
        writer.write("4;TV Plan 150 Channels;201466.00\n");
        writer.write("5;Satellite Antenna;314597.00\n");
        writer.write("6;HDMI Cable 2m;57633.00\n");
        writer.write("7;Internet Plan 200 Mbps;87395.00\n");
        writer.write("8;WiFi Extender;325538.00\n");
        writer.write("9;IP Security Camera;305084.00\n");
        writer.write("10;Business Plan 500 Mbps;316413.00\n");

        writer.close();
    }

    private static void generateSalesmen() throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter("salesmen.csv"));

        writer.write("1;97338340;Gian Franco;Robledo\n");
        writer.write("1;23894399;Harold Sneider;Alvarez Carrillo\n");
        writer.write("1;93656193;Marco;Bobadilla Reyes\n");
        writer.write("1;74771378;Maria;Cedeno Portilla\n");
        writer.write("1;55641149;Robinson;Montoya\n");

        writer.close();
    }

    private static void generateSales() throws IOException {
        Random random = new Random();

        String[] salesmenIds = {
            "1;97338340",
            "1;23894399",
            "1;93656193",
            "1;74771378",
            "1;55641149"
        };

        for (int i = 0; i < salesmenIds.length; i++) {
            BufferedWriter writer = new BufferedWriter(
                new FileWriter("sales_" + i + ".csv")
            );

            writer.write(salesmenIds[i] + "\n");

            for (int j = 0; j < 10; j++) {
                int productId = random.nextInt(10) + 1;
                int quantity = random.nextInt(20) + 1;

                writer.write(productId + ";" + quantity + "\n");
            }

            writer.close();
        }
    }
}