package com.yuanlrc.base.dao.common;

import com.yuanlrc.base.entity.common.GoodsPackage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 商品套餐数据库处理层
 * @author Administrator
 *
 */
@Repository
public interface GoodsPackageDao extends JpaRepository<GoodsPackage, Long> {

    /**
     * 根据商品套餐id查询
     * @param id
     * @return
     */
    @Query("select g from GoodsPackage g where id = :id")
    public GoodsPackage find(@Param("id") Long id);


    /**
     * 根据套餐标题查询套餐
     * @param title
     * @return
     */
    public GoodsPackage findByTitle(@Param("title")String title);


    /**
     * 根据状态查询套餐
     * @param status
     * @return
     */
    public List<GoodsPackage> findByStatus(@Param("status")int status);

}
