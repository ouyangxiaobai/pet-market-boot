package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.User;
import com.yuanlrc.base.entity.common.PetCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 宠物分类数据库处理层
 * @author Administrator
 *
 */
@Repository
public interface PetCategoryDao extends JpaRepository<PetCategory, Long>{

	/**
	 * 按照分类名称查找宠物分类信息
	 * @param name
	 * @return
	 */
	public PetCategory findByName(String name);

	/**
	 * 根据分类id查询
	 * @param id
	 * @return
	 */
	@Query("select p from PetCategory p where id = :id")
	public PetCategory find(@Param("id") Long id);


	/**
	 * 根据状态查询分类
	 * @param status
	 * @return
	 */
	@Query("select p from PetCategory p where status= :status")
	public List<PetCategory> findByStatus(@Param("status")int status);


	/**
	 * 更新增加绑定个数
	 * @param id
	 * @return
	 */
	@Transactional
	@Modifying
	@Query(value = "update ylrc_pet_category set bind_count=bind_count+1 where  id=:id",nativeQuery = true)
	public int updateAddCount(@Param("id")Long id);

	/**
	 * 更新减少绑定个数
	 * @param id
	 * @return
	 */
	@Transactional
	@Modifying
	@Query(value = "update ylrc_pet_category set bind_count=bind_count-1 where  id=:id",nativeQuery = true)
	public int updateReduceCount(@Param("id")Long id);


	/**
	 * 查询出全部商品个数
	 * @return
	 */
	@Query(value = "select sum(bind_count) from ylrc_pet_category",nativeQuery = true)
	public Integer findByCount();
}
