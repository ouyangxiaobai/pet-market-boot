package com.yuanlrc.base.dao.common;

import com.yuanlrc.base.entity.common.Blog;
import com.yuanlrc.base.entity.common.BlogCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 新闻处理层
 * @author Administrator
 *
 */
@Repository
public interface BlogDao extends JpaRepository<Blog, Long> {

    /**
     * 根据新闻id查询
     * @param id
     * @return
     */
    @Query("select b from Blog b where id = :id")
    public Blog find(@Param("id") Long id);


    /**
     * 根据标题查询新闻
     * @param title
     * @return
     */
    public Blog findByTitle(@Param("title") String title);


    /**
     * 查询最新的3条新闻
     * @return
     */
    public List<Blog> findTop3ByOrderByCreateTimeDesc();

}
