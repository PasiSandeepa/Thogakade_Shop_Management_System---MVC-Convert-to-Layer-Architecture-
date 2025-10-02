package repository;

import db.DBConnection;
import model.OrderInfo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrderManagementRepository {

    public void AddOrder(OrderInfo orderInfo) {
        String SQL = "INSERT INTO orders (OrderID, OrderDate, CustID) VALUES (?, ?, ?)";

        try (Connection connection = DBConnection.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SQL)) {

            // Check if customer exists before inserting
            if (!customerExists(connection, orderInfo.getCustID())) {
                throw new SQLException("Customer ID not found: " + orderInfo.getCustID());
            }

            preparedStatement.setString(1, orderInfo.getOrderID());
            preparedStatement.setDate(2, java.sql.Date.valueOf(orderInfo.getOrderDate())); // LocalDate → SQL Date
            preparedStatement.setString(3, orderInfo.getCustID());

            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error while saving order!", e);
        }
    }

public boolean customerExists(Connection connection, String custID) {
        String sql = "SELECT CustID FROM customer WHERE CustID = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, custID);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next(); // Customer id එක තිබ්බොත් true, නැත්නම් false
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error while checking customer existence!", e);
        }
    }
    public  void UpdateOrder(OrderInfo orderInfo){
        String SQL = "UPDATE orders SET orderDate = ?, custID = ? WHERE orderID = ?";

        try (Connection connection = DBConnection.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SQL)) {

            // Check customer exists before update
            if (!customerExists(connection, orderInfo.getCustID())) {
                throw new SQLException("Customer ID not found: " + orderInfo.getCustID());
            }

            preparedStatement.setDate(1, java.sql.Date.valueOf(orderInfo.getOrderDate()));
            preparedStatement.setString(2, orderInfo.getCustID());
            preparedStatement.setString(3, orderInfo.getOrderID());

            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected == 0) {
                throw new SQLException("No order found with ID: " + orderInfo.getOrderID());
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error while updating order!", e);
        }
    }
    public ResultSet getAll() throws SQLException {
        String SQL = "SELECT * FROM orders";
        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(SQL);
           return preparedStatement.executeQuery();
    }
    public  Integer DeleteOrder(String id){
        try (Connection connection = DBConnection.getInstance().getConnection()) {
            String SQL = "DELETE FROM orders WHERE  OrderID= ?";
            PreparedStatement preparedStatement = connection.prepareStatement(SQL);
            preparedStatement.setString(1, id);
            return preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}