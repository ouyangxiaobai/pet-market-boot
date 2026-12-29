package com.yuanlrc.base.service.common;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.common.BlogCategoryDao;
import com.yuanlrc.base.dao.common.BlogDao;
import com.yuanlrc.base.entity.common.Blog;
import com.yuanlrc.base.entity.common.BlogCategory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 新闻Service
 */
@Service
public class BlogService {
    @Autowired
    private BlogDao blogDao;

    /**
     * 根据新闻id查询
     * @param id
     * @return
     */
    public Blog find(Long id){
        return blogDao.find(id);
    }


    /**
     * 分页查询新闻列表
     * @param blog
     * @param pageBean
     * @return
     */
    public PageBean<Blog> findList(Blog blog, PageBean<Blog> pageBean){
        ExampleMatcher withMatcher = ExampleMatcher.matching().withMatcher("title", ExampleMatcher.GenericPropertyMatchers.contains());
        withMatcher = withMatcher.withIgnorePaths("status");
        Example<Blog> example = Example.of(blog, withMatcher);
        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1, pageBean.getPageSize(),sort);
        Page<Blog> findAll = blogDao.findAll(example, pageable);
        pageBean.setContent(findAll.getContent());
        pageBean.setTotal(findAll.getTotalElements());
        pageBean.setTotalPage(findAll.getTotalPages());
        return pageBean;
    }


    /**
     * 分页查询前台新闻列表
     * @param blog
     * @param pageBean
     * @return
     */
    public PageBean<Blog> findHomeList(Blog blog, PageBean<Blog> pageBean){
        ExampleMatcher withMatcher = ExampleMatcher.matching().withMatcher("title", ExampleMatcher.GenericPropertyMatchers.contains());
        Example<Blog> example = Example.of(blog, withMatcher);
        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1, pageBean.getPageSize(),sort);
        Page<Blog> findAll = blogDao.findAll(example, pageable);
        pageBean.setContent(findAll.getContent());
        pageBean.setTotal(findAll.getTotalElements());
        pageBean.setTotalPage(findAll.getTotalPages());
        return pageBean;
    }
    /**
     * 新闻添加/编辑操作
     * @param blog
     * @return
     */
    public Blog save(Blog blog){
        return blogDao.save(blog);
    }



    /**
     * 按照新闻id删除
     * @param id
     */
    public void delete(Long id){
        blogDao.deleteById(id);
    }

    /**
     * 返回新闻总数
     * @return
     */
    public long total(){
        return blogDao.count();
    }


    /**
     * 判断新闻标题是否存在，添加和编辑均可判断
     * @param title
     * @param id
     * @return
     */
    public boolean isExistTitle(String title,Long id){
        Blog byTitle = blogDao.findByTitle(title);
        if(byTitle != null){
            if(byTitle.getId().longValue() != id.longValue()){
                return true;
            }
        }
        return false;
    }

    /**
     * 查询最新的3条新闻
     * @return
     */
    public List<Blog> findTop3ByOrderByCreateTimeDesc(){
        return blogDao.findTop3ByOrderByCreateTimeDesc();
    }

}
