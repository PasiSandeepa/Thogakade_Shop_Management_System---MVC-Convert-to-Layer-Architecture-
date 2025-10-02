package service;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.OrderInfo;
import repository.OrderManagementRepository;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrderManagementServiceImpl implements OrderManagementService {

    private boolean customerExists(Connection conn, String custId) throws SQLException {

        OrderManagementRepository orderManagementRepository = new OrderManagementRepository();
        return orderManagementRepository.customerExists(conn, custId);
    }

    @Override
    public void AddOrderDetails(OrderInfo orderInfo) {
        OrderManagementRepository orderManagementRepository = new OrderManagementRepository();
        orderManagementRepository.AddOrder(orderInfo);
    }

    @Override
    public void updateOrder(OrderInfo orderInfo) {
        OrderManagementRepository orderManagementRepository = new OrderManagementRepository();
        orderManagementRepository.UpdateOrder(orderInfo);
    }

    @Override
    public ObservableList<OrderInfo> getAllOrderDetails() {
        ObservableList<OrderInfo> orderInfos = FXCollections.observableArrayList();

        try {
            OrderManagementRepository orderManagementRepository = new OrderManagementRepository();
            ResultSet all = orderManagementRepository.getAll();

            while (all.next()) {
                OrderInfo orderInfo = new OrderInfo(
                        all.getString("OrderID"),
                        all.getDate("OrderDate").toLocalDate(), // Date conversion
                        all.getString("CustID")
                );

                orderInfos.add(orderInfo);

            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return orderInfos;
    }

    @Override
    public int deleteOrder(String id) {
        OrderManagementRepository orderManagementRepository = new OrderManagementRepository();
        return orderManagementRepository.DeleteOrder(id);
    }
}






