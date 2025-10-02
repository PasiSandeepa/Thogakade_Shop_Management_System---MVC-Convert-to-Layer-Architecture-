package service;

import javafx.collections.ObservableList;
import model.OrderDetailsInfo;

public interface OrderDetailsManagementService {
    void AddOrderDetails(OrderDetailsInfo orderDetailsInfo);

    void deleteOrderDetail(String orderID, String itemCode);

    ObservableList<OrderDetailsInfo> getAllOrderDetail();

    public void updateOrderDetail(OrderDetailsInfo orderDetailsInfo);

}
