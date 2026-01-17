public abstract class AbstractService implements Service {
    private String name;
    private double price;

    public AbstractService(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String getDescription() {
        return name + " - Rp " + String.format("%,.0f", price);
    }
}