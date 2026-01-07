public class Order {
    private final String name;
    private final int quantity;
    private final double price;
    private final String street;
    private final String city;
    private final String zip;

    private static final double DISCOUNT_RATE = 0.05;
    private static final int DISCOUNT_THRESHOLD_QTY = 3;
    private static final double SHIPPING_COST_OUTSIDE_JAKARTA = 10000.0;
    private static final String JAKARTA_CITY_NAME = "Jakarta";

    public Order(String name, int quantity, double price, String street, String city, String zip) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
        this.street = street;
        this.city = city;
        this.zip = zip;
    }

    public double getSubTotal() {
        return quantity * price;
    }

    public double getDiscountedTotal() {
        double total = getSubTotal();
        if (quantity >= DISCOUNT_THRESHOLD_QTY) {
            total = total * (1.0 - DISCOUNT_RATE);
        }
        return total;
    }

    public double getShippingCost() {
        if (!city.equalsIgnoreCase(JAKARTA_CITY_NAME)) {
            return SHIPPING_COST_OUTSIDE_JAKARTA;
        }
        return 0;
    }

    public double getGrandTotal() {
        return getDiscountedTotal() + getShippingCost();
    }
    
    public String getName() { return name; }
    public String getAddress() { return street + ", " + city + " " + zip; }
}