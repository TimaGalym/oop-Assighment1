public class Store {
    private Product[] products;
    private int count;

    public Store(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Емкость не должна быть меньше 0");
        }
        this.products = new Product[capacity];
        this.count = 0;
    }

    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("товар не должен быть null");

        }
        if (count >= products.length) {
            throw new IllegalArgumentException("магазин переполнен");

        }
        products[count] = product;
        count++;
    }

    public Product findById(int id) {
        for (int i = 0; i < count; i++) {
            if (products[i].getId() == id) {
                return products[i];
            }
        }
        return null;

    }
    public boolean removeById(int id){
        int index = -1;
        for(int i = 0; i < count; i++){
            if(products[i] != null && products[i].getId() == id){
                index = i;
                break;
            }
        }
        if (index == -1){
            return false;
        }
        for(int i = index; i < count - 1; i++){
            products[i] = products[i + 1];
        }
        products[count - 1] = null;
        count--;
        return true;
    }
    public double averagePrice(){
        if(count == 0){
            return 0.0;
        }
        double sum = 0.0;
        for(int i = 0; i < count; i++){
            if(products[i] != null){
                sum += products[i].getPrice();
            }
        }
        return sum / count;
    }


}
