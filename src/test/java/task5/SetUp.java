package task5;

import org.junit.jupiter.api.BeforeEach;

public class SetUp {
    InventoryService inventoryService;

    @BeforeEach
    public void SetUp() {
        inventoryService = new InventoryService();
        inventoryService.isInventory(true);
    }
}
