package service;

import db.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import model.OrderDetailsInfo;
import repository.OrderDetailsManagementRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrderDetailsManagementServiceImpl implements OrderDetailsManagementService {
    @Override
    public void AddOrderDetails(OrderDetailsInfo orderDetailsInfo) {

        OrderDetailsManagementRepository orderDetailsManagementRepository = new OrderDetailsManagementRepository();
        orderDetailsManagementRepository.addOrderDetails(orderDetailsInfo);


    }

    @Override
    public void deleteOrderDetail(String orderID, String itemCode) {
        OrderDetailsManagementRepository orderDetailsManagementRepository = new OrderDetailsManagementRepository();
            orderDetailsManagementRepository.DeleteOrderDetails(orderID,itemCode);

    }

    @Override
    public ObservableList<OrderDetailsInfo> getAllOrderDetail() {
        ObservableList<OrderDetailsInfo> orderDetail = FXCollections.observableArrayList();
        try {
            OrderDetailsManagementRepository orderDetailsManagementRepository = new OrderDetailsManagementRepository();
            ResultSet all = orderDetailsManagementRepository.getAll();

            while (all.next()) {
                OrderDetailsInfo od = new OrderDetailsInfo(
                        all.getString("orderID"),
                        all.getString("itemCode"),
                        all.getInt("orderQTY"),
                        all.getInt("discount")
                );
                orderDetail.add(od);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orderDetail;
    }

    @Override
    public void updateOrderDetail(OrderDetailsInfo orderDetailsInfo) {
        OrderDetailsManagementRepository orderDetailsManagementRepository = new OrderDetailsManagementRepository();
        orderDetailsManagementRepository.updateOrderDetais(orderDetailsInfo);
    }

}





