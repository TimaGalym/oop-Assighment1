public class Main {

    public static void main(String[] args){
        Product milk = new Product("Milk", 450.0,10);
        Product bread = new Product("Bread", 200.0);
        Product water = new Product("Water", 500.0, 0);

        Store store = new Store(5);
        store.addProduct(milk);
        store.addProduct(bread);
        store.addProduct(water);

        System.out.println("\n=== Проверка наличия water ===");
        System.out.println("До пополнения: " + water.isAvailable());
        water.restock(5);
        System.out.println("После пополнения: " + water.isAvailable());

        System.out.println("\n=== Скидка и состояние ===");
        milk.applyDiscount(10);
        water.applyDiscount(20);
        System.out.println("Milk" + milk);
        System.out.println("Water" + water);

        System.out.println("\n=== Работа Store ===");
        System.out.println("Средняя цена: " + (Math.round(store.averagePrice() * 100.0) / 100.0));
        System.out.println("Найден milk: " + store.findById(milk.getId()));
        System.out.println("Поиск несуществующего ID: " + store.findById(999));

        boolean isRemoved = store.removeById(bread.getId());
        System.out.println("Bread удалён: " + isRemoved);
        System.out.println("Средняя цена после удаления: " + (Math.round(store.averagePrice() * 100.0) / 100.0));

        System.out.println("\n=== Проверка валидации ===");
        try {
            milk.setPrice(-50.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ожидаемая ошибка валидации: " + e.getMessage());
        }
    }

}