import java.util.ArrayList;

// Ombor: mahsulotlar va sotuvlar
public class Warehouse {
    ArrayList<Product> products = new ArrayList<>();
    ArrayList<Sale> sales = new ArrayList<>();
    int minQuantity = 5;   // shundan kam qolsa ogohlantiradi

    void addProduct(Product p) {
        products.add(p);
    }

    // Mahsulotni omborga qabul qilish
    void receive(Product p, int quantity, Supplier supplier) {
        p.quantity += quantity;
        System.out.println("Qabul qilindi: " + p.name + " - " + quantity + " ta (" + supplier.name + ")");
    }

    // Mahsulotni sotish
    void sell(Product p, int quantity) {
        if (quantity > p.quantity) {
            System.out.println("Sotilmadi: " + p.name + " yetarli emas, omborda " + p.quantity + " ta bor");
            return;
        }
        p.quantity -= quantity;
        Sale sale = new Sale(p, quantity);
        sales.add(sale);
        System.out.println("Sotildi: " + p.name + " - " + quantity + " ta, " + sale.total + " so'm");
    }

    // Qoldiqni nazorat qilish
    void showStock() {
        System.out.println("\n--- Ombordagi qoldiq ---");
        for (Product p : products) {
            String note = p.quantity < minQuantity ? "  (kam qoldi!)" : "";
            System.out.println(p.name + ": " + p.quantity + " ta" + note);
        }
    }

    // Umumiy savdo daromadi
    int totalIncome() {
        int sum = 0;
        for (Sale s : sales) {
            sum += s.total;
        }
        return sum;
    }
}
