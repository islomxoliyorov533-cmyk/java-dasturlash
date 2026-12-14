// Bitta sotuv
public class Sale {
    Product product;
    int quantity;
    int total;

    Sale(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
        this.total = product.price * quantity;
    }
}
