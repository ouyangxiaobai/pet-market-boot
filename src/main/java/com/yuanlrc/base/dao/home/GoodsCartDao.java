package com.yuanlrc.base.dao.home;

import com.yuanlrc.base.entity.home.GoodsCart;
import com.yuanlrc.base.entity.home.GoodsCollect;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 前台购物车数据库处理层
 * @author Administrator
 *
 */
@Repository
public interface GoodsCartDao extends JpaRepository<GoodsCart, Long>,JpaSpecificationExecutor<GoodsCart> {


    /**
     * 根据购物车id查询
     * @param id
     * @return
     */
    @Query("select c from GoodsCart c where id = :id")
    public GoodsCart find(@Param("id") Long id);


    /**
     * 查询该用户是否已经购物车该商品
     * @param accountId
     * @param goodsId
     * @return
     */
    public GoodsCart findByAccountIdAndPetGoodsId(@Param("accountId") Long accountId, @Param("goodsId") Long goodsId);


    /**
     * 根据用户查询购物车
     * @param accountId
     * @return
     */
    public List<GoodsCart> findByAccountId(@Param("accountId")Long accountId);


    /**
     * 根据商品id删除购物车信息
     * @param goodsId
     */
    public void deleteByPetGoodsId(@Param("goodsId")Long goodsId);
}
