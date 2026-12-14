// Ombor va savdo boshqaruv tizimi
// Talaba: Xoliyorov Islom
public class Main {
    public static void main(String[] args) {
        Warehouse ombor = new Warehouse();

        Supplier s1 = new Supplier("Agro Trade", "+998 90 111 22 33");
        Supplier s2 = new Supplier("Sut Mahsulotlari", "+998 91 444 55 66");

        Product un = new Product("Un", 9000);
        Product shakar = new Product("Shakar", 12000);
        Product sut = new Product("Sut", 11000);
        ombor.addProduct(un);
        ombor.addProduct(shakar);
        ombor.addProduct(sut);

        // 1. Omborga qabul qilish
        System.out.println("--- Qabul qilish ---");
        ombor.receive(un, 50, s1);
        ombor.receive(shakar, 30, s1);
        ombor.receive(sut, 20, s2);

        // 2. Sotish
        System.out.println("\n--- Sotish ---");
        ombor.sell(un, 10);
        ombor.sell(shakar, 28);
        ombor.sell(sut, 5);
        ombor.sell(sut, 40);   // yetarli emas

        // 3. Qoldiq nazorati
        ombor.showStock();

        // 4. Umumiy daromad
        System.out.println("\nUmumiy savdo daromadi: " + ombor.totalIncome() + " so'm");
    }
}
