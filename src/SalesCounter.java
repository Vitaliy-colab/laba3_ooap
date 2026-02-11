import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SalesCounter {
    private static final SalesCounter INSTANCE = new SalesCounter();

    private int foodCount = 0;
    private int medicineCount = 0;
    private int clothingCount = 0;
    private double totalRevenue = 0;
    private static final String LOG_FILE = "sales_log.txt";

    private SalesCounter() {
        try (FileWriter writer = new FileWriter(LOG_FILE, false)) {
            writer.write("--- Початок реєстрації продажів ---\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static SalesCounter getInstance() {
        return INSTANCE;
    }

    public void registerSale(String group, double basePrice) {
        double finalPrice = 0;

        switch (group) {
            case "Продукти харчування":
                foodCount++;
                finalPrice = basePrice * 1.05;
                break;
            case "Ліки":
                medicineCount++;
                finalPrice = basePrice * 1.10;
                break;
            case "Одяг":
                clothingCount++;
                finalPrice = basePrice * 1.15;
                break;
        }

        totalRevenue += finalPrice;
        logSale(group);
    }

    private void logSale(String group) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
        String time = dtf.format(LocalDateTime.now());

        try (FileWriter writer = new FileWriter(LOG_FILE, true)) {
            writer.write(String.format("[%s] Група: %s\n", time, group));
        } catch (IOException e) {
            System.err.println("Помилка запису у файл.");
        }
    }

    public void printStatistics() {
        System.out.println("\n--- Статистика продажів ---");
        System.out.println("Продукти харчування: " + foodCount);
        System.out.println("Ліки: " + medicineCount);
        System.out.println("Одяг: " + clothingCount);
        System.out.printf("Загальна сума (з надбавками): %.2f грн.\n", totalRevenue);
        System.out.println("Деталі записані у файл: " + LOG_FILE);
    }
}