public class Product {
    private static int nextId = 1;

    private final int id;
    private String name;
    private double price;
    private int quantity;

    public Product(String name, double price, int quantity) {
        this.id = nextId++;
        setName(name);
        setPrice(price);
        setQuantity(quantity);
    }

    public Product(String name, double price) {
        this(name, price, 1);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Вы должны ввести имя!!!");
        }
        this.name = name.trim();
    }

    public void setPrice(double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Цена должна быть больше нуля");
        }
        this.price = price;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Количество не может быть меньше 0");
        }
        this.quantity = quantity;
    }
}

