package com.yuanlrc.base.service.common;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.common.ProblemDao;
import com.yuanlrc.base.entity.common.CommonProblem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 常见问题Service
 */
@Service
public class ProblemService {
    @Autowired
    private ProblemDao problemDao;

    /**
     * 根据常见问题id查询
     * @param id
     * @return
     */
    public CommonProblem find(Long id){
        return problemDao.find(id);
    }


    /**
     * 常见问题添加/编辑操作
     * @param commonProblem
     * @return
     */
    public CommonProblem save(CommonProblem commonProblem){
        return problemDao.save(commonProblem);
    }


    /**
     * 分页查询常见问题列表
     * @param commonProblem
     * @param pageBean
     * @return
     */
    public PageBean<CommonProblem> findList(CommonProblem commonProblem, PageBean<CommonProblem> pageBean){
        ExampleMatcher withMatcher = ExampleMatcher.matching().withMatcher("title", ExampleMatcher.GenericPropertyMatchers.contains());
        Example<CommonProblem> example = Example.of(commonProblem, withMatcher);
        Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1, pageBean.getPageSize());
        Page<CommonProblem> findAll = problemDao.findAll(example, pageable);
        pageBean.setContent(findAll.getContent());
        pageBean.setTotal(findAll.getTotalElements());
        pageBean.setTotalPage(findAll.getTotalPages());
        return pageBean;
    }


    /**
     * 按照常见问题id删除
     * @param id
     */
    public void delete(Long id){
        problemDao.deleteById(id);
    }

    /**
     * 返回常见问题总数
     * @return
     */
    public long total(){
        return problemDao.count();
    }


    public List<CommonProblem> findAll(){
        return problemDao.findAll();
    }

    /**
     * 判断常见问题标题是否存在
     * @param title
     * @param id
     * @return
     */
    public Boolean isExistTitle(String title,Long id){
        CommonProblem byTitle = problemDao.findByTitle(title);
        if(byTitle!=null){
            if(!byTitle.getId().equals(id)){
                return true;
            }
        }
        return false;
    }
}
