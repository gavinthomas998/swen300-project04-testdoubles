public class DIPurchaseManager {

    private final InventoryDataSource inventoryDataSource;

    public DIPurchaseManager(InventoryDataSource inventoryDataSource) {
        this.inventoryDataSource = inventoryDataSource;
    }

    public void purchaseItem(int id, int quantity) {
        Item originalItem = inventoryDataSource.getItem(id);
        inventoryDataSource.changeInventory(id, -quantity);
    }

    public Item getItem(int id) {
        return inventoryDataSource.getItem(id);
    }

    public void increaseInventory(int id, int quantityToAdd) {
        inventoryDataSource.changeInventory(id, quantityToAdd);
    }

    public int addNewItemToInventory(String name, int quantity, double price, int reorderCutoff) {
        return inventoryDataSource.addNewItemToInventory(name, quantity, price, reorderCutoff);
    }
}
