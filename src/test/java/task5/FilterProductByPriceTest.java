package task5;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FilterProductByPriceTest extends SetUp {
    /*

    Фильтрация среди 1 товара
    Фильтрация среди нескольких
    все данные проходят фильтр
    100.00 - 250.00 - все товары пройдут фильтр

    не все данные проходят фильтр
    105.00-300.00 - 2 товара
    100.10-249.99 - 1 товар
    100-100 - 1 товар


    Пустой фильтр
    0-99.9
    250.01 - 1000

   Негативный - отрицательно число
   -1-100
   -1 -1

     */


    static Product cup = new Product("Чашка", "Посуда", 100);
    static Product plate = new Product("Тарелка", "Посуда", 110);
    static Product dress = new Product("Платье", "Одежда", 250);

    private static Stream<Arguments> generateProductsForValidFilter() {
        return Stream.of(
                Arguments.of(List.of(cup, plate, dress), 100.00, 250.00,
                        List.of(new Product("Чашка", "Посуда", 100),
                                new Product("Тарелка", "Посуда", 110),
                                new Product("Платье", "Одежда", 250))),
                Arguments.of(List.of(cup, plate, dress), 105.10, 300.00,
                        List.of(new Product("Тарелка", "Посуда", 110),
                                new Product("Платье", "Одежда", 250))),
                Arguments.of(List.of(cup, plate, dress), 101.10, 249.9,
                        List.of(new Product("Тарелка", "Посуда", 110))),
                Arguments.of(List.of(cup, plate, dress), 110.00, 110.10,
                        List.of(new Product("Тарелка", "Посуда", 110))),
                Arguments.of(List.of(cup, plate, dress), 0.00, 99.9,
                        List.of()),
                Arguments.of(List.of(cup, plate, dress), 0.00, 0.00,
                        List.of()),
                Arguments.of(List.of(cup, plate, dress), 250.01, 1000.00,
                        List.of()),
                Arguments.of(List.of(cup), 99.9, 105.00, List.of(new Product("Чашка", "Посуда", 100))),
                Arguments.of(List.of(cup), 50.0, 80.00, List.of())

        );

    }

    private static Stream<Arguments> generateProductsForInvalidFilter() {
        return Stream.of(
                Arguments.of(List.of(cup,dress), -1.0, 100.00),
                Arguments.of(List.of(cup, dress), -1.0, -1.0)

        );

    }

    @ParameterizedTest
    @MethodSource("generateProductsForValidFilter")
    @DisplayName("Получение данных по валидному фильтру")
    void getProductsWithValidFilter(List<Product> products,double minPrice, double maxPrice, List<Product> expectedProductList){
        products.forEach(inventoryService::addProduct);
        List<Product> actualProductList = inventoryService.filterProductByPrice(minPrice, maxPrice);
        assertEquals(expectedProductList, actualProductList, "Фильтрация по цене не корректна");
    }
    @ParameterizedTest
    @MethodSource("generateProductsForInvalidFilter")
    @DisplayName("Получение данных с отрицательными значениями цены")
    void getProductsWithInvalidFilter(List<Product> products,double minPrice, double maxPrice) {
        products.forEach(inventoryService::addProduct);
        assertThrows(IllegalArgumentException.class, () -> inventoryService.filterProductByPrice(minPrice, maxPrice),
                "Фильтрация с отрицательными ценами выбросит IllegalArgumentException");
    }

}
