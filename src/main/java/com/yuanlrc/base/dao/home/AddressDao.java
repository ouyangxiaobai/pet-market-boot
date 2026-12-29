package com.yuanlrc.base.dao.home;

import com.yuanlrc.base.entity.home.Address;
import com.yuanlrc.base.entity.home.GoodsCart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * 收货地址数据库处理层
 * @author Administrator
 *
 */
@Repository
public interface AddressDao extends JpaRepository<Address, Long>,JpaSpecificationExecutor<Address> {


    /**
     * 根据收货地址id查询
     * @param id
     * @return
     */
    @Query("select a from Address a where id = :id")
    public Address find(@Param("id") Long id);

    /**
     * 根据用户id查询收货地址
     * @param account
     * @return
     */
    public List<Address> findByAccountId(@Param("accountId")Long account);

}
