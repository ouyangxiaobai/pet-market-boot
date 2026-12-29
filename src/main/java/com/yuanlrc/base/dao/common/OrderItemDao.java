package com.yuanlrc.base.dao.common;

import com.yuanlrc.base.entity.common.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 订单项数据库处理层
 * @author Administrator
 *
 */
@Repository
public interface OrderItemDao extends JpaRepository<OrderItem, Long> {

    /**
     * 根据订单项id查询
     * @param id
     * @return
     */
    @Query("select o from OrderItem o where id = :id")
    public OrderItem find(@Param("id") Long id);


    /**
     * 根据订单id查询订单项
     * @param orderId
     * @return
     */
    public List<OrderItem> findByOrderId(@Param("orderId")Long orderId);

    /**
     * 根据订单id删除订单项
     * @param oid
     */
    @Transactional
    @Modifying
    @Query("delete from OrderItem o where o.order.id=:oid")
    public void deleteByOrderId(@Param("oid")Long oid);


    /**
     * 更新订单项状态
     * @param id
     * @param status
     * @return
     */
    @Transactional
    @Modifying
    @Query("update OrderItem set status=:status where id=:id")
    public int updateStatus(@Param("id")Long id,@Param("status")int status);
}
