package com.yuanlrc.base.service.home;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.home.AddressDao;
import com.yuanlrc.base.dao.home.GoodsCartDao;
import com.yuanlrc.base.entity.home.Address;
import com.yuanlrc.base.entity.home.GoodsCart;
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
 * 收货地址管理service
 * @author Administrator
 *
 */
@Service
public class AddressService {

	@Autowired
	private AddressDao addressDao;
	
	/**
	 * 根据收货地址id查询
	 * @param id
	 * @return
	 */
	public Address find(Long id){
		return addressDao.find(id);
	}

	
	/**
	 * 收货地址添加/编辑操作
	 * @param address
	 * @return
	 */
	public Address save(Address address){
		return addressDao.save(address);
	}
	

	
	/**
	 * 按照收货地址id删除
	 * @param id
	 */
	public void delete(Long id){
		addressDao.deleteById(id);
	}
	
	/**
	 * 返回总数
	 * @return
	 */
	public long total(){
		return addressDao.count();
	}


	/**
	 * 分页多条件查询收货地址列表
	 * @param address
	 * @param pageBean
	 * @return
	 */
	public PageBean<Address> findList(Address address, PageBean<Address> pageBean){
		Specification<Address> specification = new Specification<Address>() {
			@Override
			public Predicate toPredicate(Root<Address> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                Predicate predicate = criteriaBuilder.equal(root.get("account").get("id"), address.getAccount().getId());
                return predicate;
			}
		};
		Sort desc =Sort.by(Sort.Direction.DESC,"createTime");
		Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1, pageBean.getPageSize(),desc);
		Page<Address> findAll = addressDao.findAll(specification, pageable);
		pageBean.setContent(findAll.getContent());
		pageBean.setTotal(findAll.getTotalElements());
		pageBean.setTotalPage(findAll.getTotalPages());
		return pageBean;
	}

	/**
	 * 根据用户id查询收货地址
	 * @param account
	 * @return
	 */
	public List<Address> findByAccountId(Long account){
		return addressDao.findByAccountId(account);
	}

	/**
	 * 查询所有收货地址
	 * @return
	 */
	public List<Address> findAll(){
		return addressDao.findAll();
	}

}
