public class OrderProcessor {

    private static final String day = "21";
    private static final String month = "10";
    private static final String year = "2025";

    private static String getDateString() {
        return day + "/" + month + "/" + year;
    }

    public void printOrderSummary(Order order) {
        System.out.println("=== ORDER SUMMARY ===");
        System.out.println("Customer: " + order.getName());
        System.out.println("Alamat : " + order.getAddress());
        System.out.println("Tanggal: " + getDateString());
        System.out.println("Total Harga: " + order.getGrandTotal()); 
        System.out.println("======================");
    }

    public static void main(String[] args) {
        Order orderData = new Order(
            "Budi", 
            4, 
            12000.0, 
            "Jl. Melati No.1", 
            "Depok", 
            "16416"
        );
        
        OrderProcessor processor = new OrderProcessor();
        processor.printOrderSummary(orderData);
    }
}