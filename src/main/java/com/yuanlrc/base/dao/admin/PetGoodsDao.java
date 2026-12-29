package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.common.PetGoods;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * 商品数据库处理层
 * @author Administrator
 *
 */
@Repository
public interface PetGoodsDao extends JpaRepository<PetGoods, Long>,JpaSpecificationExecutor<PetGoods> {

	/**
	 * 按照名称查找商品信息
	 * @param name
	 * @return
	 */
	public PetGoods findByName(String name);

	/**
	 * 根据商品id查询
	 * @param id
	 * @return
	 */
	@Query("select p from PetGoods p where id = :id")
	public PetGoods find(@Param("id") Long id);


	/**
	 * 根据状态查询商品
	 * @param status
	 * @return
	 */
	public List<PetGoods>findByStatus(@Param("status")int status);


	/**
	 * 查询出最新的6条数据
	 * @return
	 */
	public List<PetGoods> findTop6ByStatusOrderByCreateTimeDesc(@Param("status")int status);

	/**
	 *根据浏览量查询4条数据
	 * @return
	 */
	public List<PetGoods> findTop4ByStatusOrderByViewDesc(@Param("status")int status);

	/**
	 *根据创建时间查询3条数据
	 * @return
	 */
	public List<PetGoods> findTop3ByStatusOrderByCreateTimeDesc(@Param("status")int status);


	/**
	 * 查询出成交额最高的9条数据
	 * @param status
	 * @return
	 */
	public List<PetGoods> findTop9ByStatusOrderByDealDesc(@Param("status")int status);

	/**
	 * 更新商品库存
	 * @param numbers
	 * @param id
	 * @return
	 */
	//#{}  :id
	@Transactional
	@Modifying
	@Query(value = "update ylrc_pet_goods set stock=:numbers where id=:id",nativeQuery = true)
	public int updateGoodsStock(@Param("numbers")int numbers,@Param("id")Long id);


	/**
	 * 更新商品评分
	 * @param rate
	 * @param id
	 * @return
	 */
	@Transactional
	@Modifying
	@Query("update PetGoods set rate=:rate where id=:id")
	public int updateGoodsRate(@Param("id")Long id,@Param("rate")BigDecimal rate);
}
