package repository;

import db.DBConnection;
import model.ItemInfo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ItemManagementRepository {
    public ResultSet  getAll() throws SQLException {
        String SQL = "SELECT * FROM item";
        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(SQL);
        return preparedStatement.executeQuery();

    }
    public void addItem(ItemInfo itemInfo){
        String SQL = "INSERT INTO item VALUES(?,?,?,?,?)";

        try (Connection connection = DBConnection.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SQL)) {

            preparedStatement.setString(1, itemInfo.getItemCode());
            preparedStatement.setString(2, itemInfo.getDescription());
            preparedStatement.setString(3, itemInfo.getPackSize());
            preparedStatement.setDouble(4, itemInfo.getUnitPrice());
            preparedStatement.setInt(5, itemInfo.getQtyOnHand());

            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error while saving item!", e);
        }

    }
    public  boolean UpdateItem(String itemCode, String description, String packSize, Double unitPrice, Integer qtyOnHand){
        String SQL = "UPDATE item SET description=?, packSize=?, unitPrice=?, qtyOnHand=? WHERE itemCode=?";
        Connection connection = null;
        try {
            connection = DBConnection.getInstance().getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(SQL);


            preparedStatement.setString(1, description);
            preparedStatement.setString(2, packSize);
            preparedStatement.setDouble(3, unitPrice);
            preparedStatement.setInt(4, qtyOnHand);
            preparedStatement.setString(5, itemCode);

//            int affectedRows = preparedStatement.executeUpdate();
//            return affectedRows > 0;
            return preparedStatement.executeUpdate() > 0;


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
    public Integer DeleteItem(String id){
        try (Connection connection = DBConnection.getInstance().getConnection()) {
            String SQL = "DELETE FROM item WHERE itemCode = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(SQL);
            preparedStatement.setString(1, id);
            return preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
