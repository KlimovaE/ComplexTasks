package task5;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FilterProductByCategoryTest extends SetUp {
    /*
    позитивные кейсы
    все данные проходят фильтр
    не все данные проходят фильтр
    ни один (нет товаров, несуществующая категория)
    фильтрация при закрытом складе

    негативный фильтр null
     */

    static Product cup = new Product("Чашка", "Посуда", 100);
    static Product plate = new Product("Тарелка", "Посуда", 110);
    static Product dress = new Product("Платье", "Одежда", 250);

    public static Stream<Arguments> generateProductsForPositiveCases() {
        return Stream.of(
                Arguments.of(List.of(cup, plate),
                        cup.getCategory(),
                        List.of(new Product("Чашка", "Посуда", 100), new Product("Тарелка", "Посуда", 110))),
                Arguments.of(List.of(cup, plate, dress),
                        dress.getCategory(),
                        List.of(new Product("Платье", "Одежда", 250))),
                Arguments.of(List.of(cup, plate), dress.getCategory(), List.of())
        );
    }

    @ParameterizedTest
    @MethodSource("generateProductsForPositiveCases")
    @DisplayName("Получение товаров по фильтру")
    void getProductsByFilter(List<Product> products, String filter, List<Product> expectedProductList) {
        products.forEach(inventoryService::addProduct);
        List<Product> actualProductList = inventoryService.filterProductByCategory(filter);
        assertEquals(expectedProductList, actualProductList, "Фильтрация продуктов некорректна");
    }
    @Test
    @DisplayName("Фильтрация товаров при закрытом складе")
    void getProductByFilterIsInventoryOff() {
        inventoryService.addProduct(cup);
        inventoryService.isInventory(false);
        List<Product> actualPriductList = inventoryService.filterProductByCategory(cup.getCategory());
        assertEquals(List.of(new Product("Чашка", "Посуда", 100)), actualPriductList,
                "При закрытом складе фильтрация доступна");
    }

    @Test
    @DisplayName("Фильтрация товаров по фильтру null")
    void getProductByNullFilter() {
        inventoryService.addProduct(cup);
        List<Product> actualPriductList = inventoryService.filterProductByCategory(null);
        assertEquals(List.of(), actualPriductList, "При null фильтре будет пустой список");
    }

}
