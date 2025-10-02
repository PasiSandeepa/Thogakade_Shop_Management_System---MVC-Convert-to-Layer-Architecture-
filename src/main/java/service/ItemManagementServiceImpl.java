package service;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.ItemInfo;
import repository.ItemManagementRepository;

import java.sql.ResultSet;
import java.sql.SQLException;

public class ItemManagementServiceImpl implements ItemManagementService {

    @Override
    public void AddItemDetails(ItemInfo itemInfo) {
        ItemManagementRepository itemManagementRepository = new ItemManagementRepository();
        itemManagementRepository.addItem(itemInfo);
    }

    @Override
    public ObservableList<ItemInfo> getAllItemInfo() {
        ObservableList<ItemInfo> itemInfos = FXCollections.observableArrayList();

        try {
            ItemManagementRepository itemManagementRepository = new ItemManagementRepository();
            ResultSet all = itemManagementRepository.getAll();

            while (all.next()) {
                ItemInfo itemInfo = new ItemInfo(
                        all.getString("itemCode"),
                        all.getString("description"),
                        all.getString("packSize"),
                        all.getDouble("unitPrice"),
                        all.getInt("qtyOnHand")

                );
                itemInfos.add(itemInfo);

            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return itemInfos;
    }

    @Override
    public boolean Updateitem(String itemCode, String description, String packSize, Double unitPrice, Integer qtyOnHand) {

        ItemManagementRepository itemManagementRepository = new ItemManagementRepository();
        return itemManagementRepository.UpdateItem(itemCode, description, packSize, unitPrice, qtyOnHand);

    }


    @Override
    public int deleteitem(String id) {
        ItemManagementRepository itemManagementRepository = new ItemManagementRepository();
        return itemManagementRepository.DeleteItem(id);

    }
}

