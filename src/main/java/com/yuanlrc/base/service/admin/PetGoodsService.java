package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.PetGoodsDao;
import com.yuanlrc.base.entity.common.PetGoods;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import javax.persistence.criteria.*;
import java.math.BigDecimal;
import java.util.List;

/**
 * 商品管理service
 * @author Administrator
 *
 */
@Service
public class PetGoodsService {

	@Autowired
	private PetGoodsDao petGoodsDao;
	
	/**
	 * 根据商品id查询
	 * @param id
	 * @return
	 */
	public PetGoods find(Long id){
		return petGoodsDao.find(id);
	}
	
	/**
	 * 按照商品名称查询商品
	 * @param name
	 * @return
	 */
	public PetGoods findByName(String name){
		return petGoodsDao.findByName(name);
	}
	
	/**
	 * 商品添加/编辑操作
	 * @param petGoods
	 * @return
	 */
	public PetGoods save(PetGoods petGoods){
		return petGoodsDao.save(petGoods);
	}

	/**
	 * 分页多条件查询
	 * @param petGoods
	 * @param pageBean
	 * @return
	 */
	public PageBean<PetGoods> findList(PetGoods petGoods, PageBean<PetGoods> pageBean){
		Specification<PetGoods> specification = new Specification<PetGoods>() {
			@Override
			public Predicate toPredicate(Root<PetGoods> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
				Predicate predicate = criteriaBuilder.like(root.get("name"), "%"+(petGoods.getName()==null?"":petGoods.getName())+"%");
				if(petGoods.getStatus()==1){
					Predicate equal = criteriaBuilder.equal(root.get("status"), petGoods.getStatus());
					predicate = criteriaBuilder.and(predicate, equal);
				}
				if(petGoods.getMinPrice()!=0 || petGoods.getMaxPrice()!=0){
					Predicate price = criteriaBuilder.between(root.get("price"), petGoods.getMinPrice(), petGoods.getMaxPrice());
					predicate = criteriaBuilder.and(predicate, price);
				}
				if(!"-1".equals(petGoods.getCategoryIds()) && petGoods.getCategoryIds()!=null  && petGoods.getCategoryIds()!=""){
					Path<Object> objectPath = root.get("petCategory").get("id");
					CriteriaBuilder.In<Object> in = criteriaBuilder.in(objectPath);
					String substring = petGoods.getCategoryIds().substring(0, petGoods.getCategoryIds().length() - 1);
					String[] split = substring.split(",");
					for(String sp:split){
						in.value(Long.valueOf(sp));
					}
					predicate = criteriaBuilder.and(predicate, in);
				}
				return predicate;
			}
		};
		Sort desc =Sort.by(Sort.Direction.DESC,"createTime");
		if(petGoods.getView()==1){
			desc=Sort.by(Sort.Direction.DESC, "price");
		}
		if(petGoods.getView()==2){
			desc=Sort.by(Sort.Direction.DESC, "view");
		}
		Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1, pageBean.getPageSize(),desc);
		Page<PetGoods> findAll = petGoodsDao.findAll(specification, pageable);

		pageBean.setContent(findAll.getContent());
		pageBean.setTotal(findAll.getTotalElements());
		pageBean.setTotalPage(findAll.getTotalPages());
		return pageBean;
	}
	
	/**
	 * 判断商品名称是否存在，添加和编辑均可判断
	 * @param name
	 * @param id
	 * @return
	 */
	public boolean isExistName(String name,Long id){
		PetGoods byName = petGoodsDao.findByName(name);
		if(byName != null){
			if(byName.getId().longValue() != id.longValue()){
				return true;
			}
		}
		return false;
	}
	
	/**
	 * 按照商品id删除
	 * @param id
	 */
	public void delete(Long id){
		petGoodsDao.deleteById(id);
	}
	
	/**
	 * 返回商品总数
	 * @return
	 */
	public long total(){
		return petGoodsDao.count();
	}

	/**
	 * 查询出最新的6条数据
	 * @return
	 */
	public List<PetGoods> findTop6ByOrderByCreateTime(int status){
		return petGoodsDao.findTop6ByStatusOrderByCreateTimeDesc(status);
	}

	/**
	 *根据浏览量查询4条数据
	 * @return
	 */
	public List<PetGoods> findTop4ByOrderByViewDesc(int status){
		return petGoodsDao.findTop4ByStatusOrderByViewDesc(status);
	}

	/**
	 *根据创建时间查询3条数据
	 * @return
	 */
	public List<PetGoods> findTop3ByOrderByCreateTimeDesc(int status){
		return petGoodsDao.findTop3ByStatusOrderByCreateTimeDesc(status);
	}

	/**
	 * 查询出成交额最高的9条数据
	 * @param status
	 * @return
	 */
	public List<PetGoods> findTop9ByStatusOrderByDealDesc(int status){
		return petGoodsDao.findTop9ByStatusOrderByDealDesc(status);
	}

	public List<PetGoods>findByStatus(int status){
	 	return petGoodsDao.findByStatus(status);
	}

	/**
	 * 更新商品评分
	 * @param rate
	 * @param id
	 * @return
	 */
	public int updateGoodsRate(Long id,BigDecimal rate){
		return petGoodsDao.updateGoodsRate(id,rate);
	}
}
