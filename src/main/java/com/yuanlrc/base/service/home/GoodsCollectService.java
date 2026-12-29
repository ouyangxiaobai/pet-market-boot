package com.yuanlrc.base.service.home;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.home.GoodsCollectDao;
import com.yuanlrc.base.entity.home.GoodsCollect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import javax.persistence.criteria.*;
import java.util.List;

/**
 * 收藏管理service
 * @author Administrator
 *
 */
@Service
public class GoodsCollectService {

	@Autowired
	private GoodsCollectDao goodsCollectDao;
	
	/**
	 * 根据收藏id查询
	 * @param id
	 * @return
	 */
	public GoodsCollect find(Long id){
		return goodsCollectDao.find(id);
	}

	
	/**
	 * 收藏添加/编辑操作
	 * @param goodsCollect
	 * @return
	 */
	public GoodsCollect save(GoodsCollect goodsCollect){
		return goodsCollectDao.save(goodsCollect);
	}
	

	
	/**
	 * 按照收藏id删除
	 * @param id
	 */
	public void delete(Long id){
		goodsCollectDao.deleteById(id);
	}
	
	/**
	 * 返回总数
	 * @return
	 */
	public long total(){
		return goodsCollectDao.count();
	}


	/**
	 * 分页多条件查询收藏列表
	 * @param goodsCollect
	 * @param pageBean
	 * @return
	 */
	public PageBean<GoodsCollect> findList(GoodsCollect goodsCollect, PageBean<GoodsCollect> pageBean){
		Specification<GoodsCollect> specification = new Specification<GoodsCollect>() {
			@Override
			public Predicate toPredicate(Root<GoodsCollect> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                Predicate predicate = criteriaBuilder.equal(root.get("account").get("id"), goodsCollect.getAccount().getId());
                return predicate;
			}
		};
		Sort desc =Sort.by(Sort.Direction.DESC,"createTime");
		Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1, pageBean.getPageSize(),desc);
		Page<GoodsCollect> findAll = goodsCollectDao.findAll(specification, pageable);
		pageBean.setContent(findAll.getContent());
		pageBean.setTotal(findAll.getTotalElements());
		pageBean.setTotalPage(findAll.getTotalPages());
		return pageBean;
	}

	/**
	 * 查询该用户是否已经收藏该商品
	 * @param accountId
	 * @param goodsId
	 * @return
	 */
	public GoodsCollect findByAccountIdAndPetGoodsId(Long accountId,Long goodsId){
		return goodsCollectDao.findByAccountIdAndPetGoodsId(accountId,goodsId);
	}


	/**
	 * 根据用户查询收藏商品
	 * @param accountId
	 * @return
	 */
	public List<GoodsCollect> findByAccountId(Long accountId){
		return goodsCollectDao.findByAccountId(accountId);
	}
}
