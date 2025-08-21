package task5;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class AddProductTest extends SetUp {
    /*
    1. Позитивные кейсы
    Склад открыт
    Добавление товара в несуществующую категорию(создается категория, добавляется товар)
    Добавление товара в существующую категорию
    Добавление товара в разные категории
    Добавление товаров-дубликатов

    Негативные
    Склад закрыт - товар не добавляется
    Невалидные данные товара(null-поля, без значения и только пробелы)

    Добавление null продукта - NPE

     */

    static Product cup = new Product("Чашка", "Посуда", 100);
    static Product plate = new Product("Тарелка", "Посуда", 110);
    static Product dress = new Product("Платье", "Одежда", 250);

    private static Stream<Arguments> generateInvalidProduct() {
        return Stream.of(
                Arguments.of(new Product(null, "Одежда", 250)),
                Arguments.of(new Product("", "Одежда", 250)),
                Arguments.of(new Product("   ", "Одежда", 250)),
                Arguments.of(new Product("Тарелка", null, 110)),
                Arguments.of(new Product("Тарелка", "", 110)),
                Arguments.of(new Product("Тарелка", "   ", 110)),
                Arguments.of(new Product("Чашка","Посуда", -1.0))
        );
    }

    private static Stream<Arguments> generateProductsDifferentCategories() {
        return Stream.of(
                Arguments.of(
                        List.of(cup, plate, dress)
                )
        );
    }

    @Test
    @DisplayName("Добавление товара в несуществующую категорию")
    void addProductToNotExistCategory() {
        Map<String, List<Product>> storage = inventoryService.getStorage();
        int initialStorageSize = storage.size();
        inventoryService.addProduct(plate);
        int actualStorageSize = storage.size();
        //Размер мапы +1
        assertEquals(initialStorageSize + 1, actualStorageSize, "Размер мапы увеличился на 1 добавленный продукт");
        //В мапе появилась Категория Тарелки(Посуда)
        assertTrue(storage.containsKey(plate.getCategory()), "Должна создаться новая категория " + plate.getCategory());
        //В категории есть товар Посуда
        assertTrue(storage.get(plate.getCategory()).contains(new Product("Тарелка", "Посуда", 110)),
                "В категории " + plate.getCategory() + "должен быть товар " + plate);
    }

    @Test
    @DisplayName("Добавление товара в существующую категорию")
    void addProductToExistCategory() {
        Map<String, List<Product>> storage = inventoryService.getStorage();
        int initialStorageSize = storage.size();
        inventoryService.addProduct(plate);
        inventoryService.addProduct(cup);
        int actualStorageSize = storage.size();
        //Размер мапы +1
        assertEquals(initialStorageSize + 1, actualStorageSize,
                "Размер мапы увеличился на количество добавленных продуктов");
        //Размер списка категории Посуда 2
        assertEquals(2, storage.get(plate.getCategory()).size(),
                "Размер списка товаров категории" + plate.getCategory() + " должен увеличиться на количество добавленных товаров");
        //В категории есть товар Чашка
        assertTrue(storage.get(plate.getCategory()).contains(new Product("Чашка", "Посуда", 100)),
                "В категории " + plate.getCategory() + "должен быть товар " + cup);
    }

    @ParameterizedTest
    @MethodSource("generateProductsDifferentCategories")
    @DisplayName("Добавление товаров в разные категории")
    void addProductToDifferentCategory(List<Product> products) {
        Map<String, List<Product>> storage = inventoryService.getStorage();
        int initialStorageSize = storage.size();
        products.forEach(inventoryService::addProduct);
        int actualStorageSize = storage.size();
        //Размер мапы увеличился на количество добавленных категорий
        assertEquals(2, actualStorageSize,
                "Размер мапы (количество категорий) увеличился на количество добавленных продуктов");
        //Размер списка категории Посуда - 2 продукта
        assertEquals(2, storage.get(plate.getCategory()).size(),
                "Размер списка товаров категории" + plate.getCategory() + " должен увеличиться на количество добавленных товаров");
        //Размер списка категории Одежда - 1 продукт
        assertEquals(1, storage.get(dress.getCategory()).size(),
                "Размер списка товаров категории" + dress.getCategory() + " должен увеличиться на количество добавленных товаров");

        //Категория Одежда содержит товар Платье
        assertTrue(storage.get(dress.getCategory()).contains(new Product("Платье", "Одежда", 250)),
                "В категории " + dress.getCategory() + "должен быть товар " + dress);
    }

    @Test
    @DisplayName("Добавление товара-дубликата")
    void addDuplicateProduct() {
        Map<String, List<Product>> storage = inventoryService.getStorage();
        int initialStorageSize = storage.size();
        inventoryService.addProduct(plate);
        inventoryService.addProduct(plate);
        int actualStorageSize = storage.size();
        //Размер мапы +1
        assertEquals(initialStorageSize + 1, actualStorageSize, "Размер мапы увеличился на 1 добавленный продукт");
        //Размер списка категория Посуда стал 2
        assertEquals(2, storage.get(plate.getCategory()).size(),
                "Добавился дубль товара и размер списка равен количеству добавленных товаров");

    }

    @Test
    @DisplayName("Невозможность добавить товар на закрытый склад")
    void addProductThenStorageOff() {
        Map<String, List<Product>> storage = inventoryService.getStorage();
        inventoryService.addProduct(plate);
        int initialStorageSize = storage.size();//1
        inventoryService.isInventory(false);//закрываем склад
        inventoryService.addProduct(dress);//добавляем товар на закрытый склад
        int actualStorageSize = storage.size();//1
        //После добавления на закрытый склад размер мапы не изменился
        assertEquals(initialStorageSize, actualStorageSize,
                "Размер мапы при добавлении товара на закрытый склад не должен измениться");
        //В мапе отсутствует категория Одежда
        assertFalse(storage.containsKey(dress.getCategory()),
                "При закрытом складе не должна создаться категория добавляемого товара");

    }

    @ParameterizedTest
    @MethodSource("generateInvalidProduct")
    @DisplayName("Добавление товаров одной категории")
    void addProductToSingleCategory(Product product) {
        assertThrows(IllegalArgumentException.class, () -> inventoryService.addProduct(product),
                "Добавление товаров с невалидными полями выбрасывает IllegalArgumentException");
    }

    @Test
    @DisplayName("Добавление null продукта")
    void addNullProduct() {
        assertThrows(NullPointerException.class, () -> inventoryService.addProduct(null),
            "Добавление null продукта вызывает NullPointerException");

    }

}




