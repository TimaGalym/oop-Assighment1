public class ProductTest {
    public static void main(String[] args) {

        Product milk = new Product("Milk", 450.0, 10);
        check("имя сохранено", milk.getName().equals("Milk"));
        check("цена сохранена", Math.abs(milk.getPrice() - 450.0) < 0.001);
        check("количество сохранено", milk.getQuantity() == 10);
        check("товар доступен", milk.isAvailable());


        Product bread = new Product("Bread", 200.0);
        check("количество по умолчанию равно 1", bread.getQuantity() == 1);


        milk.applyDiscount(10.0);
        check("скидка 10% снижает цену до 405.0", Math.abs(milk.getPrice() - 405.0) < 0.001);

        Product water = new Product("Water", 500.0, 0);
        check("остаток 0 означает недоступность", !water.isAvailable());
        water.restock(5);
        check("пополнение делает товар доступным", water.isAvailable() && water.getQuantity() == 5);


        Store emptyStore = new Store(2);
        check("средняя цена пустого магазина равна 0.0", emptyStore.averagePrice() == 0.0);

        Store store = new Store(2);
        store.addProduct(milk);
        check("молоко добавлено", store.findById(milk.getId()) == milk);
        check("молоко найдено по id", store.findById(milk.getId()) != null);
        check("молоко удалено по id", store.removeById(milk.getId()));


        Store smallStore = new Store(1);
        smallStore.addProduct(bread);
        check("первый товар поместился", smallStore.findById(bread.getId()) != null);

        try {
            new Product("", 100.0, 1);
            check("пустое имя отклонено", false);
        } catch (IllegalArgumentException e) {
            check("пустое имя отклонено", true);
        }

        try {
            milk.setPrice(-50.0);
            check("отрицательная цена отклонена", false);
        } catch (IllegalArgumentException e) {
            check("отрицательная цена отклонена", true);
        }

        try {
            water.restock(0);
            check("нулевое пополнение отклонено", false);
        } catch (IllegalArgumentException e) {
            check("нулевое пополнение отклонено", true);
        }

        try {
            smallStore.addProduct(water);
            check("второй товар отклонён при полном магазине", false);
        } catch (IllegalArgumentException e) {
            check("второй товар отклонён при полном магазине", true);
        }
    }

    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }
}