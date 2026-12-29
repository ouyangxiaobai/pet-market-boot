package com.yuanlrc.base.dao.home;

import com.yuanlrc.base.entity.home.GoodsComment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 商品评论数据库处理层
 * @author Administrator
 *
 */
@Repository
public interface GoodsCommentDao extends JpaRepository<GoodsComment, Long>,JpaSpecificationExecutor<GoodsComment> {


    /**
     * 根据商品评论id查询
     * @param id
     * @return
     */
    @Query("select g from GoodsComment g where id = :id")
    public GoodsComment find(@Param("id") Long id);

    /**
     * 根据用户id查询商品评论
     * @param account
     * @return
     */
    public List<GoodsComment> findByAccountId(@Param("accountId") Long account);

    /**
     * 根据商品id查询评论
     * @param petGoodsId
     * @return
     */
    public  List<GoodsComment> findByPetGoodsId(@Param("petGoodsId")Long petGoodsId);

}
