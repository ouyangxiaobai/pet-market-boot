package com.yuanlrc.base.dao.common;

import com.yuanlrc.base.entity.common.About;
import com.yuanlrc.base.entity.common.BlogCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 新闻分类处理层
 * @author Administrator
 *
 */
@Repository
public interface BlogCategoryDao extends JpaRepository<BlogCategory, Long> {

    /**
     * 根据新闻分类id查询
     * @param id
     * @return
     */
    @Query("select b from BlogCategory b where id = :id")
    public BlogCategory find(@Param("id") Long id);


    /**
     * 根据名称查询新闻分类
     * @param name
     * @return
     */
    public BlogCategory findByName(@Param("name")String name);


    /**
     * 根据状态查询新闻分类
     * @param status
     * @return
     */
    public List<BlogCategory> findByStatus(@Param("status")int status);

}
