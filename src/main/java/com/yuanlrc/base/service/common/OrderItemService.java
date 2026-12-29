package com.yuanlrc.base.service.common;

import com.yuanlrc.base.dao.common.OrderItemDao;
import com.yuanlrc.base.entity.common.OrderItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 订单项Service
 */
@Service
public class OrderItemService {
    @Autowired
    private OrderItemDao orderItemDao;

    /**
     * 根据订单项id查询
     * @param id
     * @return
     */
    public OrderItem find(Long id){
        return orderItemDao.find(id);
    }



    /**
     * 订单项添加/编辑操作
     * @param orderItem
     * @return
     */
    public OrderItem save(OrderItem orderItem){
        return orderItemDao.save(orderItem);
    }



    /**
     * 按照订单项id删除
     * @param id
     */
    public void delete(Long id){
        orderItemDao.deleteById(id);
    }

    /**
     * 返回订单项总数
     * @return
     */
    public long total(){
        return orderItemDao.count();
    }


    /**
     * 根据订单id查询订单项
     * @param orderId
     * @return
     */
    public List<OrderItem> findByOrOrderId(Long orderId){
        return orderItemDao.findByOrderId(orderId);
    }

    /**
     * 更新订单项状态
     * @param id
     * @param status
     * @return
     */
    public int updateStatus(Long id,int status){
        return orderItemDao.updateStatus(id,status);
    }
}
