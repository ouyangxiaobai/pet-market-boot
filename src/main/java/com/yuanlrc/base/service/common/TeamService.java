package com.yuanlrc.base.service.common;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.common.AboutDao;
import com.yuanlrc.base.dao.common.TeamDao;
import com.yuanlrc.base.entity.admin.User;
import com.yuanlrc.base.entity.common.About;
import com.yuanlrc.base.entity.common.Team;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 我们团队Service
 */
@Service
public class TeamService {
    @Autowired
    private TeamDao teamDao;

    /**
     * 根据我们团队id查询
     * @param id
     * @return
     */
    public Team find(Long id){
        return teamDao.find(id);
    }


    /**
     * 我们团队添加/编辑操作
     * @param team
     * @return
     */
    public Team save(Team team){
        return teamDao.save(team);
    }

    /**
     * 分页查询团队列表
     * @param team
     * @param pageBean
     * @return
     */
    public PageBean<Team> findList(Team team, PageBean<Team> pageBean){
        ExampleMatcher withMatcher = ExampleMatcher.matching().withMatcher("name", ExampleMatcher.GenericPropertyMatchers.contains());
        withMatcher = withMatcher.withIgnorePaths("status");
        Example<Team> example = Example.of(team, withMatcher);
        Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1, pageBean.getPageSize());
        Page<Team> findAll = teamDao.findAll(example, pageable);
        pageBean.setContent(findAll.getContent());
        pageBean.setTotal(findAll.getTotalElements());
        pageBean.setTotalPage(findAll.getTotalPages());
        return pageBean;
    }
    /**
     * 按照我们团队id删除
     * @param id
     */
    public void delete(Long id){
        teamDao.deleteById(id);
    }

    /**
     * 返回我们团队总数
     * @return
     */
    public long total(){
        return teamDao.count();
    }

    /**
     * 查询所有的团队
     * @return
     */
    public List<Team> findAll(){
        return teamDao.findAll();
    }

}
