package bo;

import bean.Order_bean;
import bean.OrderDetail_bean;
import dao.Order_dao;

public class Order_bo {
    Order_dao orderDao = new Order_dao();

    // Hàm thêm order
    public boolean addOrder(Order_bean orderBean, OrderDetail_bean detailBean) {
        return orderDao.addOrder(orderBean, detailBean);
    }
}
