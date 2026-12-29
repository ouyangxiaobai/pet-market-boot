package com.yuanlrc.base.dao.common;

import com.yuanlrc.base.entity.common.About;
import com.yuanlrc.base.entity.common.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 关于我们数据库处理层
 * @author Administrator
 *
 */
@Repository
public interface AboutDao extends JpaRepository<About, Long> {

    /**
     * 根据关于我们id查询
     * @param id
     * @return
     */
    @Query("select a from About a where id = :id")
    public About find(@Param("id") Long id);


    public About findTop1ByOrderByCreateTimeDesc();
}
