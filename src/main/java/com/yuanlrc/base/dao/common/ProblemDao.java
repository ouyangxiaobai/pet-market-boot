package com.yuanlrc.base.dao.common;

import com.yuanlrc.base.entity.common.CommonProblem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * 常见问题数据库处理层
 * @author Administrator
 *
 */
@Repository
public interface ProblemDao extends JpaRepository<CommonProblem, Long> {

    /**
     * 根据常见问题id查询
     * @param id
     * @return
     */
    @Query("select p from CommonProblem p where id = :id")
    public CommonProblem find(@Param("id") Long id);


    /**
     * 根据常见问题标题查询
     * @param title
     * @return
     */
    public CommonProblem findByTitle(@Param("title")String title);

}
