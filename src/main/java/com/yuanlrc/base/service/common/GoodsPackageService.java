package com.yuanlrc.base.service.common;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.common.GoodsPackageDao;
import com.yuanlrc.base.entity.common.GoodsPackage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.annotation.Resources;
import java.util.List;

/**
 * 商品套餐Service
 */
@Service
public class GoodsPackageService {

    @Autowired
    private GoodsPackageDao goodsPackageDao;

    /**
     * 根据商品套餐id查询
     * @param id
     * @return
     */
    public GoodsPackage find(Long id){
        return goodsPackageDao.find(id);
    }


    /**
     * 商品套餐添加/编辑操作
     * @param goodsPackage
     * @return
     */
    public GoodsPackage save(GoodsPackage goodsPackage){
        return goodsPackageDao.save(goodsPackage);
    }

    /**
     * 按照商品套餐id删除
     * @param id
     */
    public void delete(Long id){
        goodsPackageDao.deleteById(id);
    }

    /**
     * 返回商品套餐总数
     * @return
     */
    public long total(){
        return goodsPackageDao.count();
    }


    /**
     * 商品套餐分页查询
     * @param goodsPackage
     * @param pageBean
     * @return
     */
    public PageBean<GoodsPackage> findList(GoodsPackage goodsPackage, PageBean<GoodsPackage> pageBean){
        ExampleMatcher withMatcher = ExampleMatcher.matching().withMatcher("title", ExampleMatcher.GenericPropertyMatchers.contains());
        withMatcher = withMatcher.withIgnorePaths("money","status");
        Example<GoodsPackage> example = Example.of(goodsPackage, withMatcher);
        Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1, pageBean.getPageSize());
        Page<GoodsPackage> findAll = goodsPackageDao.findAll(example, pageable);
        pageBean.setContent(findAll.getContent());
        pageBean.setTotal(findAll.getTotalElements());
        pageBean.setTotalPage(findAll.getTotalPages());
        return pageBean;
    }
    /**
     * 根据套餐标题查询套餐
     * @param title
     * @return
     */
    public GoodsPackage findByTitle(String title){
        return goodsPackageDao.findByTitle(title);
    }


    /**
     * 根据状态查询套餐
     * @param status
     * @return
     */
    public List<GoodsPackage> findByStatus(int status){
        return goodsPackageDao.findByStatus(status);
    }
}
