package com.yuanlrc.base.dao.common;

import com.yuanlrc.base.entity.common.Account;
import com.yuanlrc.base.entity.common.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * 订单数据库处理层
 * @author Administrator
 *
 */
@Repository
public interface OrderDao extends JpaRepository<Order, Long>,JpaSpecificationExecutor<Order> {

    /**
     * 根据订单id查询
     * @param id
     * @return
     */
    @Query("select o from Order o where id = :id")
    public Order find(@Param("id") Long id);

    /**
     * 根据用户id查询订单
     * @param accountId
     * @return
     */
    public List<Order> findByAccountId(@Param("accountId")Long accountId);

}
