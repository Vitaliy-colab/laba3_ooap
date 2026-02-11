import java.util.Random;

public class Main {
    public static void main(String[] args) {
        SalesCounter counter = SalesCounter.getInstance();
        Random random = new Random();
        String[] groups = {"Продукти харчування", "Ліки", "Одяг"};

        System.out.println("Система продажу товарів активована...");

        for (int i = 0; i < 10; i++) {
            String randomGroup = groups[random.nextInt(groups.length)];
            double randomBasePrice = 10 + (500 - 10) * random.nextDouble(); // ціна від 10 до 500

            counter.registerSale(randomGroup, randomBasePrice);
            System.out.println("Продано: " + randomGroup);
        }

        counter.printStatistics();
    }
}