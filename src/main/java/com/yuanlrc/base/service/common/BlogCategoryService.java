package com.yuanlrc.base.service.common;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.common.AboutDao;
import com.yuanlrc.base.dao.common.BlogCategoryDao;
import com.yuanlrc.base.entity.admin.User;
import com.yuanlrc.base.entity.common.About;
import com.yuanlrc.base.entity.common.Account;
import com.yuanlrc.base.entity.common.BlogCategory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 新闻分类Service
 */
@Service
public class BlogCategoryService {
    @Autowired
    private BlogCategoryDao blogCategoryDao;

    /**
     * 根据新闻分类id查询
     * @param id
     * @return
     */
    public BlogCategory find(Long id){
        return blogCategoryDao.find(id);
    }
    /**
     * 分页查询新闻分类列表
     * @param blogCategory
     * @param pageBean
     * @return
     */
    public PageBean<BlogCategory> findList(BlogCategory blogCategory, PageBean<BlogCategory> pageBean){
        ExampleMatcher withMatcher = ExampleMatcher.matching().withMatcher("name", ExampleMatcher.GenericPropertyMatchers.contains());
        withMatcher = withMatcher.withIgnorePaths("status");
        Example<BlogCategory> example = Example.of(blogCategory, withMatcher);
        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1, pageBean.getPageSize(),sort);
        Page<BlogCategory> findAll = blogCategoryDao.findAll(example, pageable);
        pageBean.setContent(findAll.getContent());
        pageBean.setTotal(findAll.getTotalElements());
        pageBean.setTotalPage(findAll.getTotalPages());
        return pageBean;
    }

    /**
     * 新闻分类添加/编辑操作
     * @param blogCategory
     * @return
     */
    public BlogCategory save(BlogCategory blogCategory){
        return blogCategoryDao.save(blogCategory);
    }



    /**
     * 按照新闻分类id删除
     * @param id
     */
    public void delete(Long id){
        blogCategoryDao.deleteById(id);
    }

    /**
     * 返回新闻分类总数
     * @return
     */
    public long total(){
        return blogCategoryDao.count();
    }


    /**
     * 判断新闻分类名称是否存在，添加和编辑均可判断
     * @param name
     * @param id
     * @return
     */
    public boolean isExistName(String name,Long id){
        BlogCategory byName = blogCategoryDao.findByName(name);
        if(byName != null){
            if(byName.getId().longValue() != id.longValue()){
                return true;
            }
        }
        return false;
    }
    /**
     * 根据状态查询新闻分类
     * @param status
     * @return
     */
    public List<BlogCategory> findByStatus(int status){
        return blogCategoryDao.findByStatus(status);
    }

}
