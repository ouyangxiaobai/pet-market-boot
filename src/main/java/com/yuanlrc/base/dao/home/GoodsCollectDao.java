package com.yuanlrc.base.dao.home;

import com.yuanlrc.base.entity.common.Account;
import com.yuanlrc.base.entity.home.GoodsCollect;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * 前台收藏商品数据库处理层
 * @author Administrator
 *
 */
@Repository
public interface GoodsCollectDao extends JpaRepository<GoodsCollect, Long>,JpaSpecificationExecutor<GoodsCollect> {


    /**
     * 根据收藏id查询
     * @param id
     * @return
     */
    @Query("select g from GoodsCollect g where id = :id")
    public GoodsCollect find(@Param("id") Long id);


    /**
     * 查询该用户是否已经收藏该商品
     * @param accountId
     * @param goodsId
     * @return
     */
    public GoodsCollect findByAccountIdAndPetGoodsId(@Param("accountId")Long accountId,@Param("goodsId")Long goodsId);

    /**
     * 根据用户查询收藏商品
     * @param accountId
     * @return
     */
    public List<GoodsCollect> findByAccountId(@Param("accountId")Long accountId);

}
