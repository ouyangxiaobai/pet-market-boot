package com.yuanlrc.base.service.common;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.dao.admin.PetGoodsDao;
import com.yuanlrc.base.dao.common.AboutDao;
import com.yuanlrc.base.dao.common.AccountDao;
import com.yuanlrc.base.dao.common.OrderDao;
import com.yuanlrc.base.dao.common.OrderItemDao;
import com.yuanlrc.base.dao.home.GoodsCartDao;
import com.yuanlrc.base.entity.common.*;
import com.yuanlrc.base.util.SessionUtil;
import com.yuanlrc.base.util.StringUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.util.List;

/**
 * 关于我们Service
 */
@Service
public class AboutService {
    @Autowired
    private AboutDao aboutDao;

    /**
     * 根据关于我们id查询
     * @param id
     * @return
     */
    public About find(Long id){
        return aboutDao.find(id);
    }


    /**
     * 关于我们添加/编辑操作
     * @param about
     * @return
     */
    public About save(About about){
        return aboutDao.save(about);
    }



    /**
     * 按照关于我们id删除
     * @param id
     */
    public void delete(Long id){
       aboutDao.deleteById(id);
    }

    /**
     * 返回关于我们总数
     * @return
     */
    public long total(){
        return aboutDao.count();
    }

    public About findTop1ByOrderByCreateTimeDesc(){
        return aboutDao.findTop1ByOrderByCreateTimeDesc();
    }
}
