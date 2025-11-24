import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.DecimalFormat;
import java.util.Scanner;

class CurrencyConverter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#,##0.00");

        try {
            // 1. Currency Selection
            System.out.println("--- Real-Time Currency Converter ---");
            System.out.print("Enter Base Currency (e.g., USD): ");
            String baseCurrency = scanner.nextLine().toUpperCase().trim();

            System.out.print("Enter Target Currency (e.g., INR): ");
            String targetCurrency = scanner.nextLine().toUpperCase().trim();

            // 2. Amount Input
            System.out.print("Enter Amount to Convert: ");
            double amount = scanner.nextDouble();

            // 3. Fetch Exchange Rates (Standard Java - No External Libs)
            String urlStr = "https://api.exchangerate-api.com/v4/latest/" + baseCurrency;
            URL url = java.net.URI.create(urlStr).toURL();
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.connect();

            int responseCode = conn.getResponseCode();

            if (responseCode != 200) {
                throw new RuntimeException("HttpResponseCode: " + responseCode);
            } else {
                // Read response
                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder response = new StringBuilder();
                String inputLine;
                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
                in.close();

                // 4. Parse Logic (Manual parsing to avoid external JARs)
                String jsonString = response.toString();
                double rate = extractRate(jsonString, targetCurrency);

                if (rate != -1) {
                    // 5. Convert and Display
                    double convertedAmount = amount * rate;
                    System.out.println("\n--------------------------------");
                    System.out.println("Result: " + df.format(amount) + " " + baseCurrency + 
                                       " = " + df.format(convertedAmount) + " " + targetCurrency);
                    System.out.println("Exchange Rate used: " + rate);
                    System.out.println("--------------------------------");
                } else {
                    System.out.println("Error: Currency " + targetCurrency + " not found in exchange rates.");
                }
            }

        } catch (Exception e) {
            System.out.println("Error: Invalid currency code or network issue.");
            // e.printStackTrace(); // Uncomment for debugging
        } finally {
            scanner.close();
        }
    }

    // Helper method to find rate in JSON string without using a library
    private static double extractRate(String json, String target) {
        // Look for "TARGET":
        String searchKey = "\"" + target + "\":"; 
        int index = json.indexOf(searchKey);

        if (index == -1) return -1; // Not found

        // Move index to the start of the value
        int start = index + searchKey.length();
        
        // Find the end of the value (comma or closing brace)
        int end = json.indexOf(",", start);
        if (end == -1) end = json.indexOf("}", start); // Case for last item

        String rateStr = json.substring(start, end);
        return Double.parseDouble(rateStr);
    }
}