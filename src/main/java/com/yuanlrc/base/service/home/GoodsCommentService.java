package com.yuanlrc.base.service.home;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.home.GoodsCommentDao;
import com.yuanlrc.base.entity.home.GoodsComment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 商品评论管理service
 * @author Administrator
 *
 */
@Service
public class GoodsCommentService {

	@Autowired
	private GoodsCommentDao goodsCommentDao;
	
	/**
	 * 根据商品评论id查询
	 * @param id
	 * @return
	 */
	public GoodsComment find(Long id){
		return goodsCommentDao.find(id);
	}

	
	/**
	 * 商品评论添加/编辑操作
	 * @param goodsComment
	 * @return
	 */
	public GoodsComment save(GoodsComment goodsComment){
		return goodsCommentDao.save(goodsComment);
	}


	/**
	 * 分页查询评论列表
	 * @param goodsComment
	 * @param pageBean
	 * @return
	 */
	public PageBean<GoodsComment> findList(GoodsComment goodsComment, PageBean<GoodsComment> pageBean){
		Example<GoodsComment> example = Example.of(goodsComment);
		Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1, pageBean.getPageSize());
		Page<GoodsComment> findAll = goodsCommentDao.findAll(example, pageable);
		pageBean.setContent(findAll.getContent());
		pageBean.setTotal(findAll.getTotalElements());
		pageBean.setTotalPage(findAll.getTotalPages());
		return pageBean;
	}


	/**
	 * 按照商品评论id删除
	 * @param id
	 */
	public void delete(Long id){
		goodsCommentDao.deleteById(id);
	}
	
	/**
	 * 返回总数
	 * @return
	 */
	public long total(){
		return goodsCommentDao.count();
	}



	/**
	 * 根据用户id查询商品评论
	 * @param account
	 * @return
	 */
	public List<GoodsComment> findByAccountId(Long account){
		return goodsCommentDao.findByAccountId(account);
	}

	/**
	 * 查询所有商品评论
	 * @return
	 */
	public List<GoodsComment> findAll(){
		return goodsCommentDao.findAll();
	}

	/**
	 * 根据商品id查询评论
	 * @param petGoodsId
	 * @return
	 */
	public  List<GoodsComment> findByPetGoodsId(Long petGoodsId){
		return goodsCommentDao.findByPetGoodsId(petGoodsId);
	}

}
