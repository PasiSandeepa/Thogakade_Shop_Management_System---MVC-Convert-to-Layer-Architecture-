package repository;

import db.DBConnection;
import model.CustomerInfo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerManagementRepository {
    public ResultSet getAll() throws SQLException {
        String SQL = "SELECT * FROM item";
        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM customer");
        return preparedStatement.executeQuery();
    }
    public void addCustomer(CustomerInfo customerInfo){
        try (Connection connection =DBConnection.getInstance().getConnection()){

            String SQL = "INSERT INTO customer VALUES(?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement preparedStatement = connection.prepareStatement(SQL);


            preparedStatement.setString(1, customerInfo.getCustID());
            preparedStatement.setString(2, customerInfo.getCustTitle());
            preparedStatement.setString(3, customerInfo.getCustName());
            preparedStatement.setString(4, customerInfo.getDob());
            preparedStatement.setDouble(5, customerInfo.getSalary());
            preparedStatement.setString(6, customerInfo.getCustAddress());
            preparedStatement.setString(7, customerInfo.getCity());
            preparedStatement.setString(8, customerInfo.getProvince());
            preparedStatement.setString(9, customerInfo.getPostalCode());
            preparedStatement.setString(10, customerInfo.getCustPassword());

            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
    public  boolean UpdateCustomer(String CustTitle, String CustName, String DOB, String Salary,
                                String Address, String City, String Province,
                                String PostalCode, String Password, String CustId){
        String SQL = "UPDATE customer SET custTitle=?, custName=?, dob=?, salary=?, " +
                "custAddress=?, city=?, province=?, postalCode=?, custPassword=? WHERE custID=?";
        try (Connection connection = DBConnection.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SQL)) {


            preparedStatement.setString(1, CustTitle);
            preparedStatement.setString(2, CustName);
            preparedStatement.setString(3, DOB);
            preparedStatement.setDouble(4, Double.parseDouble(Salary));
            preparedStatement.setString(5, Address);
            preparedStatement.setString(6, City);
            preparedStatement.setString(7, Province);
            preparedStatement.setString(8, PostalCode);
            preparedStatement.setString(9, Password);
            preparedStatement.setString(10, CustId);


            int affectedRows = preparedStatement.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

    } public Integer DeleteCustomer(String id ){
        try (Connection connection = DBConnection.getInstance().getConnection()) {
            String SQL = "DELETE FROM customer WHERE CustID = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(SQL);
            preparedStatement.setString(1, id);
            return preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
