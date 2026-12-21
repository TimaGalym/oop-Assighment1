public class Product {
    private static int nextId = 1;

    private final int id;
    private String name;
    private double price;
    private int quantity;
    private boolean available;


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

    public double getPrice(){
        return price;
    }

    public int getQuantity(){
        return quantity;
    }
    public boolean isAvailable(){
        return available;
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
        updateAvailability();
    }
    public void restock(int amount){
        if(amount <= 0){
            throw new IllegalArgumentException("Нельзя пополнить на ноль или на минус");
        }
        this.quantity += amount;
        updateAvailability();
    }
    public void applyDiscount(double percent){
        if(percent <= 0 || percent >= 100){
            throw new IllegalArgumentException("Скидка должна быть больше 0 и меньше 100");
        } else {
            this.price = this.price * (1.0 - percent / 100.0);
        }
    }


    public void updateAvailability(){
        this.available = this.quantity > 0;
    }
    @Override
    public String toString(){
        return "Product{" +
                "id =" + id +
                ", name =" + name + "\n" +
                ", price =" + price + "\n" +
                ", quantity =" + quantity +
                '}';
    }

}

