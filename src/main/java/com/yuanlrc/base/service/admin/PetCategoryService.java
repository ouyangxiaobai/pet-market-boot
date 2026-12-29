package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.PetCategoryDao;
import com.yuanlrc.base.entity.common.PetCategory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.domain.ExampleMatcher.GenericPropertyMatchers;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 宠物分类管理service
 * @author Administrator
 *
 */
@Service
public class PetCategoryService {

	@Autowired
	private PetCategoryDao petCategoryDao;
	
	/**
	 * 根据分类id查询
	 * @param id
	 * @return
	 */
	public PetCategory find(Long id){
		return petCategoryDao.find(id);
	}
	
	/**
	 * 按照分类名称查询分类
	 * @param name
	 * @return
	 */
	public PetCategory findByName(String name){
		return petCategoryDao.findByName(name);
	}
	
	/**
	 * 宠物分类添加/编辑操作
	 * @param petCategory
	 * @return
	 */
	public PetCategory save(PetCategory petCategory){
		return petCategoryDao.save(petCategory);
	}
	
	/**
	 * 分页查询分类列表
	 * @param petCategory
	 * @param pageBean
	 * @return
	 */
	public PageBean<PetCategory> findList(PetCategory petCategory,PageBean<PetCategory> pageBean){
		ExampleMatcher withMatcher = ExampleMatcher.matching().withMatcher("name", GenericPropertyMatchers.contains());
		withMatcher = withMatcher.withIgnorePaths("status","bindCount");
		Example<PetCategory> example = Example.of(petCategory, withMatcher);
		Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1, pageBean.getPageSize());
		Page<PetCategory> findAll = petCategoryDao.findAll(example, pageable);
		pageBean.setContent(findAll.getContent());
		pageBean.setTotal(findAll.getTotalElements());
		pageBean.setTotalPage(findAll.getTotalPages());
		return pageBean;
	}
	
	/**
	 * 判断分类名称是否存在，添加和编辑均可判断
	 * @param name
	 * @param id
	 * @return
	 */
	public boolean isExistName(String name,Long id){
		PetCategory byName = petCategoryDao.findByName(name);
		if(byName != null){
			if(byName.getId().longValue() != id.longValue()){
				return true;
			}
		}
		return false;
	}
	
	/**
	 * 按照分类id删除
	 * @param id
	 */
	public void delete(Long id){
		petCategoryDao.deleteById(id);
	}
	
	/**
	 * 返回分类总数
	 * @return
	 */
	public long total(){
		return petCategoryDao.count();
	}
	/**
	 * 根据状态查询分类
	 * @param status
	 * @return
	 */
	public List<PetCategory> findByStatus(int status){
		return petCategoryDao.findByStatus(status);
	}


	/**
	 * 更新增加绑定个数
	 * @param id
	 * @return
	 */
	public int updateAddCount(Long id){
		return petCategoryDao.updateAddCount(id);
	}

	/**
	 * 更新减少绑定个数
	 * @param id
	 * @return
	 */
	public int updateReduceCount(Long id){
		return petCategoryDao.updateReduceCount(id);
	}


	/**
	 * 查询出全部分类个数
	 * @return
	 */
	public Integer findByCount(){
		return petCategoryDao.findByCount();
	}
}
