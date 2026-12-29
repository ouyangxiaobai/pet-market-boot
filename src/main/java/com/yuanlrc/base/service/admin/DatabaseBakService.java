package com.yuanlrc.base.service.admin;
import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
/**
 * 数据库备份service
 */
import org.springframework.stereotype.Service;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.DatabaseBakDao;
import com.yuanlrc.base.entity.admin.DatabaseBak;
import com.yuanlrc.base.util.StringUtil;

@Service
public class DatabaseBakService {

	@Autowired
	private OperaterLogService operaterLogService;
	@Autowired
	private DatabaseBakDao databaseBakDao;
	@Value("${ylrc.database.backup.dir}")
	private String backUpDir;
	@Value("${ylrc.database.backup.username}")
	private String dbUsername;
	@Value("${ylrc.database.backup.password}")
	private String dbPwd;
	@Value("${ylrc.database.backup.database.name}")
	private String dbName;
	
	private Logger log = LoggerFactory.getLogger(DatabaseBakService.class);
	
	/**
	 * 分页查找数据库备份记录
	 * @param operaterLog
	 * @param pageBean
	 * @return
	 */
	public PageBean<DatabaseBak> findList(PageBean<DatabaseBak> pageBean){
		Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1, pageBean.getPageSize());
		Page<DatabaseBak> findAll = databaseBakDao.findAll(pageable);
		pageBean.setContent(findAll.getContent());
		pageBean.setTotal(findAll.getTotalElements());
		pageBean.setTotalPage(findAll.getTotalPages());
		return pageBean;
	}
	
	/**
	 * 添加或修改数据库备份记录
	 * @param databaseBak
	 * @return
	 */
	public DatabaseBak save(DatabaseBak databaseBak){
		return databaseBakDao.save(databaseBak);
	}
	
	/**
	 * 根据id查询
	 * @param id
	 * @return
	 */
	public DatabaseBak find(Long id){
		return databaseBakDao.find(id);
	}
	
	/**
	 * 根据id删除
	 * @param id
	 */
	public void delete(Long id){
		databaseBakDao.deleteById(id);
	}
	
	/**
	 * 备份数据库
	 */
	public void backup(){
        throw new UnsupportedOperationException("External commands disabled");
	}
	
	/**
	 * 还原数据库
	 * @param id
	 */
	public void restore(Long id){
        throw new UnsupportedOperationException("External commands disabled");
	}
	
	/**
	 * 备份总数
	 * @return
	 */
	public long total(){
		return databaseBakDao.count();
	}
}
