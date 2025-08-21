package task5;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class getProductsByCategoryTest extends SetUp{
    /*
    получение товаров - в мапе 1 категория
    получение товаров - в мапе несколько категорий
    получения товара при закрытом складе

    Несуществующая категория - OutOfStockException
    В категории(в мапе нет товаров) нет товаров - OutOfStockException


    значение категории null - NPE
     */
    static Product cup = new Product("Чашка", "Посуда", 100);
    static Product plate = new Product("Тарелка", "Посуда", 110);
    static Product dress = new Product("Платье", "Одежда", 250);

    private static Stream<Arguments> generateProductsDifferentTypes() {
        return Stream.of(
                Arguments.of(List.of(cup, plate, dress),
                        cup.getCategory(),
                        List.of(new Product("Чашка", "Посуда", 100),
                                new Product("Тарелка", "Посуда", 110)
                        ))
        );
    }


    @Test
    @DisplayName("Получение товара из единственной категории")
    void getProductsFromSingleCategory() {
        inventoryService.addProduct(cup);
        List<Product> actualProductsList = inventoryService.getProductsByCategory(cup.getCategory());
        int actualListSize = actualProductsList.size();
        //Размер списка продуктов
        assertEquals(1, actualListSize,
                "Размер списка товаров категории равен количеству добавленных продуктов");
        //Наличие продукта в полученном списке
        assertEquals(new Product("Чашка", "Посуда", 100), actualProductsList.get(0),
                "Продукты должны соответствовать");

    }
    @Test
    @DisplayName("Получение товара при закрытом складе")
    void getProductsFromSingleCategoryWhenIsInventoryOff() {
        inventoryService.addProduct(cup);
        inventoryService.isInventory(false);
        List<Product> actualProductsList = inventoryService.getProductsByCategory(cup.getCategory());
        int actualListSize = actualProductsList.size();
        //Размер списка продуктов
        assertEquals(1, actualListSize,
                "Размер списка товаров категории равен количеству добавленных продуктов");
        //Наличие продукта в полученном списке
        assertEquals(new Product("Чашка", "Посуда", 100), actualProductsList.get(0),
                "Продукты должны соответствовать");

    }
    @ParameterizedTest
    @MethodSource("generateProductsDifferentTypes")
    @DisplayName("Получение товара при наличии различных категорий")
    void getProductsDifferentCategoriesExist(List<Product> addProducts, String category, List<Product> expectedProductList) {
        addProducts.forEach(inventoryService::addProduct);
        List<Product> actualProductList = inventoryService.getProductsByCategory(category);
        assertEquals(expectedProductList, actualProductList, "Списки продуктов должны совпадать");
    }

    @Test
    @DisplayName("Получение товаров несуществующей категории")
    void getProductsNotExistCategory() {
        inventoryService.addProduct(cup);
        assertThrows(OutOfStockException.class, () ->inventoryService.getProductsByCategory(dress.getCategory()),
                "В результате запроса товаров по несуществующей категории будет OutOfStockException");
    }

    @Test
    @DisplayName("Получении товаров из пустой категории")
    void getProductFromEmptyCategory() {
        assertThrows(OutOfStockException.class, ()->inventoryService.getProductsByCategory(cup.getCategory()),
                "Запрос товаров из пустой категории вызовет OutOfStockException");
    }

    @Test
    @DisplayName("Получение товаров по null-категории")
    void getProductNullCategory() {
        assertThrows(OutOfStockException.class, ()-> inventoryService.getProductsByCategory(null),
                "null категория вызовет OutOfStockException");
    }

}
