public class Main {
    public static void main(String[] args) {
        EcommerceService service = new EcommerceService();

        service.addProduct(new Product("P101", "Mechanical Keyboard", 3499.0));
        service.addProduct(new Product("P102", "Wireless Mouse", 1299.0));

        System.out.println("=== First Lookup (Cache Miss) ===");
        service.getProductById("P101");

        System.out.println("\n=== Second Lookup (Cache Hit) ===");
        service.getProductById("P101");

        System.out.println("\n=== Placing Order ===");
        service.placeOrder("vivendrayav819@gmail.com", "P101");
    }
}