package task5;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InventoryService {
    //category:List<Product>
    //Посуда:[товар1, товар2, товар3]

    private boolean isInventoryOpen;
    private Map<String, List<Product>> storage = new HashMap<>();

    public void isInventory(boolean status){
        this.isInventoryOpen = status;
    }

    public boolean isInventoryOpen() {
        return isInventoryOpen;
    }

    public Map<String, List<Product>> getStorage() {
        return storage;
    }

    //Кружка, Посуда, 150.0
    public void addProduct(Product product) {

        if(!isInventoryOpen) {
            System.out.println("Склад закрыт! Добавление товара невозможно");
            return;
        }

        if(
                product.getName() == null || product.getName().replaceAll("\\s+", "").isEmpty()
                        || product.getCategory() == null || product.getCategory().replaceAll("\\s+", "").isEmpty()
                        || product.getPrice() < 0
        ) {
            throw new IllegalArgumentException("Значение поля продукта null или пустое");
        }

        if(!storage.containsKey(product.getCategory())) {
            storage.put(product.getCategory(), new ArrayList<>());        }

        storage.get(product.getCategory()).add(product);
        System.out.println("Добавлен товар: " + product);
    }

    public List<Product> getProductsByCategory(String category) {
        List<Product> productsListByCategory = storage.get(category);

        if(productsListByCategory == null || productsListByCategory.isEmpty()) {
            throw new OutOfStockException("Товар отсутствует");
        }
        return productsListByCategory;
    }

    public List<Product> filterProductByCategory(String category) {
        return storage.entrySet().stream()
                .filter(entry -> entry.getKey().equals(category))
                //Посуда:товар1, товар2, товар
                .flatMap(entry ->entry.getValue().stream())
                        .toList();

    }

    public List<Product> filterProductByPrice(double minPrice, double maxPrice) {
        if(minPrice < 0 || maxPrice <0 ) {
            throw new IllegalArgumentException("Цена не может быть меньше нуля");
        }

        return storage.values().stream()
                .flatMap(List::stream)
                .filter(product -> product.getPrice()>=minPrice && product.getPrice() <= maxPrice)
                .toList();

    }

}
