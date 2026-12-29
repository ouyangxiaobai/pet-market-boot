package com.yuanlrc.base.dao.common;

import com.yuanlrc.base.entity.common.About;
import com.yuanlrc.base.entity.common.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * 我们团队数据库处理层
 * @author Administrator
 *
 */
@Repository
public interface TeamDao extends JpaRepository<Team, Long> {

    /**
     * 根据我们团队id查询
     * @param id
     * @return
     */
    @Query("select t from Team t where id = :id")
    public Team find(@Param("id") Long id);

}
