package com.yuanlrc.base.service.home;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.home.GoodsCartDao;
import com.yuanlrc.base.dao.home.GoodsCollectDao;
import com.yuanlrc.base.entity.home.GoodsCart;
import com.yuanlrc.base.entity.home.GoodsCollect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.util.List;

/**
 * 购物车管理service
 * @author Administrator
 *
 */
@Service
public class GoodsCartService {

	@Autowired
	private GoodsCartDao goodsCartDao;
	
	/**
	 * 根据购物车id查询
	 * @param id
	 * @return
	 */
	public GoodsCart find(Long id){
		return goodsCartDao.find(id);
	}

	
	/**
	 * 购物车添加/编辑操作
	 * @param goodsCart
	 * @return
	 */
	public GoodsCart save(GoodsCart goodsCart){
		return goodsCartDao.save(goodsCart);
	}
	

	
	/**
	 * 按照购物车id删除
	 * @param id
	 */
	public void delete(Long id){
		goodsCartDao.deleteById(id);
	}
	
	/**
	 * 返回总数
	 * @return
	 */
	public long total(){
		return goodsCartDao.count();
	}


	/**
	 * 分页多条件查询购物车列表
	 * @param goodsCart
	 * @param pageBean
	 * @return
	 */
	public PageBean<GoodsCart> findList(GoodsCart goodsCart, PageBean<GoodsCart> pageBean){
		Specification<GoodsCart> specification = new Specification<GoodsCart>() {
			@Override
			public Predicate toPredicate(Root<GoodsCart> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                Predicate predicate = criteriaBuilder.equal(root.get("account").get("id"), goodsCart.getAccount().getId());
                return predicate;
			}
		};
		Sort desc =Sort.by(Sort.Direction.DESC,"createTime");
		Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1, pageBean.getPageSize(),desc);
		Page<GoodsCart> findAll = goodsCartDao.findAll(specification, pageable);
		pageBean.setContent(findAll.getContent());
		pageBean.setTotal(findAll.getTotalElements());
		pageBean.setTotalPage(findAll.getTotalPages());
		return pageBean;
	}

	/**
	 * 查询该用户是否已经购物车该商品
	 * @param accountId
	 * @param goodsId
	 * @return
	 */
	public GoodsCart findByAccountIdAndPetGoodsId(Long accountId,Long goodsId){
		return goodsCartDao.findByAccountIdAndPetGoodsId(accountId,goodsId);
	}

	/**
	 * 根据用户查询购物车
	 * @param accountId
	 * @return
	 */
	public List<GoodsCart> findByAccountId(Long accountId){
		return goodsCartDao.findByAccountId(accountId);
	}

	public void deleteByPetGoodsId(Long goodsId){
		goodsCartDao.deleteByPetGoodsId(goodsId);
	}
}
