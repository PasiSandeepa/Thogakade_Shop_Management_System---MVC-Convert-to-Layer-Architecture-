package service;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.CustomerInfo;
import repository.CustomerManagementRepository;

import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerManagementServiceImpl implements CustomerManagementService {

    @Override
    public void addCustomerDetails(CustomerInfo customerInfo) {
        CustomerManagementRepository customerManagementRepository = new CustomerManagementRepository();
        customerManagementRepository.addCustomer(customerInfo);
    }

    @Override
    public boolean updateCustomer(String CustTitle, String CustName, String DOB, String Salary,
                                  String Address, String City, String Province,
                                  String PostalCode, String Password, String CustId) {

        CustomerManagementRepository customerManagementRepository = new CustomerManagementRepository();
        return customerManagementRepository.UpdateCustomer(
                CustTitle, CustName, DOB, Salary,
                Address, City, Province, PostalCode,
                Password, CustId
        );

    }

    @Override
    public ObservableList<CustomerInfo> getAllCustomerInfo() {
        ObservableList<CustomerInfo> customerInfos = FXCollections.observableArrayList();

        try {
            CustomerManagementRepository customerManagementRepository = new CustomerManagementRepository();
            ResultSet resultSet = customerManagementRepository.getAll();

            while (resultSet.next()) {
                CustomerInfo customerInfo = new CustomerInfo(
                        resultSet.getString("custID"),
                        resultSet.getString("custTitle"),
                        resultSet.getString("custName"),
                        resultSet.getString("dob"),
                        resultSet.getDouble("salary"),
                        resultSet.getString("custAddress"),
                        resultSet.getString("city"),
                        resultSet.getString("province"),
                        resultSet.getString("postalCode"),
                        resultSet.getString("custPassword")
                );
                customerInfos.add(customerInfo);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return customerInfos;
    }


    @Override
    public int deleteCustomer(String id) {
        CustomerManagementRepository customerManagementRepository = new CustomerManagementRepository();
        return customerManagementRepository.DeleteCustomer(id);
    }

}
