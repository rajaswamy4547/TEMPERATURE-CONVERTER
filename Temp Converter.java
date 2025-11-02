import java.util.Scanner;

public class TemperatureConverter {
    
    // Convert Celsius to Fahrenheit
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32;
    }
    
    // Convert Fahrenheit to Celsius
    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5.0 / 9.0;
    }
    
    // Convert Celsius to Kelvin
    public static double celsiusToKelvin(double celsius) {
        return celsius + 273.15;
    }
    
    // Convert Kelvin to Celsius
    public static double kelvinToCelsius(double kelvin) {
        return kelvin - 273.15;
    }
    
    // Convert Fahrenheit to Kelvin
    public static double fahrenheitToKelvin(double fahrenheit) {
        return celsiusToKelvin(fahrenheitToCelsius(fahrenheit));
    }
    
    // Convert Kelvin to Fahrenheit
    public static double kelvinToFahrenheit(double kelvin) {
        return celsiusToFahrenheit(kelvinToCelsius(kelvin));
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n╔═══════════════════════════════════════════╗");
            System.out.println("║      TEMPERATURE CONVERTER                ║");
            System.out.println("╠═══════════════════════════════════════════╣");
            System.out.println("║  1. Celsius to Fahrenheit                 ║");
            System.out.println("║  2. Fahrenheit to Celsius                 ║");
            System.out.println("║  3. Celsius to Kelvin                     ║");
            System.out.println("║  4. Kelvin to Celsius                     ║");
            System.out.println("║  5. Fahrenheit to Kelvin                  ║");
            System.out.println("║  6. Kelvin to Fahrenheit                  ║");
            System.out.println("║  7. Exit                                  ║");
            System.out.println("╚═══════════════════════════════════════════╝");
            System.out.print("Enter your choice (1-7): ");
            
            int choice = scanner.nextInt();
            
            if (choice == 7) {
                System.out.println("\nThank you for using Temperature Converter!");
                break;
            }
            
            if (choice < 1 || choice > 7) {
                System.out.println("Invalid choice! Please try again.");
                continue;
            }
            
            System.out.print("Enter temperature value: ");
            double temperature = scanner.nextDouble();
            double result = 0;
            String from = "";
            String to = "";
            
            switch (choice) {
                case 1:
                    result = celsiusToFahrenheit(temperature);
                    from = "Celsius";
                    to = "Fahrenheit";
                    break;
                case 2:
                    result = fahrenheitToCelsius(temperature);
                    from = "Fahrenheit";
                    to = "Celsius";
                    break;
                case 3:
                    result = celsiusToKelvin(temperature);
                    from = "Celsius";
                    to = "Kelvin";
                    break;
                case 4:
                    result = kelvinToCelsius(temperature);
                    from = "Kelvin";
                    to = "Celsius";
                    break;
                case 5:
                    result = fahrenheitToKelvin(temperature);
                    from = "Fahrenheit";
                    to = "Kelvin";
                    break;
                case 6:
                    result = kelvinToFahrenheit(temperature);
                    from = "Kelvin";
                    to = "Fahrenheit";
                    break;
            }
            
            System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
            System.out.printf("%.2f° %s = %.2f° %s\n", temperature, from, result, to);
            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        }
        
        scanner.close();
    }
}
