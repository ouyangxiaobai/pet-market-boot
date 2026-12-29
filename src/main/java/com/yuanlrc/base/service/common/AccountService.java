package com.yuanlrc.base.service.common;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.common.AccountDao;
import com.yuanlrc.base.entity.common.Account;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

/**
 * 前台用户
 */
@Service
public class AccountService {
    @Autowired
    private AccountDao accountDao;

    /**
     * 根据前台用户id查询
     * @param id
     * @return
     */
    public Account find(Long id){
        return accountDao.find(id);
    }

    /**
     * 按照用户名查找用户
     * @param username
     * @return
     */
    public Account findByUsername(String username){
        return accountDao.findByUsername(username);
    }

    /**
     * 前台用户添加/编辑操作
     * @param account
     * @return
     */
    public Account save(Account account){
        return accountDao.save(account);
    }


    /**
     * 分页查询前台用户列表
     * @param account
     * @param pageBean
     * @return
     */
    public PageBean<Account> findList(Account account, PageBean<Account> pageBean){
        ExampleMatcher withMatcher = ExampleMatcher.matching().withMatcher("username", ExampleMatcher.GenericPropertyMatchers.contains());
        withMatcher = withMatcher.withIgnorePaths("status","sex","balance");
        Example<Account> example = Example.of(account, withMatcher);
        Sort sort = Sort.by(Sort.Direction.DESC, "createTime");
        Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1, pageBean.getPageSize(),sort);
        Page<Account> findAll = accountDao.findAll(example, pageable);
        pageBean.setContent(findAll.getContent());
        pageBean.setTotal(findAll.getTotalElements());
        pageBean.setTotalPage(findAll.getTotalPages());
        return pageBean;
    }

    /**
     * 判断前台用户名是否存在，添加和编辑均可判断
     * @param username
     * @param id
     * @return
     */
    public boolean isExistUsername(String username,Long id){
        Account account = accountDao.findByUsername(username);
        if(account != null){
            //表示用户名存在，接下来判断是否是编辑用户的本身
            if(account.getId().longValue() != id.longValue()){
                return true;
            }
        }
        return false;
    }

    /**
     * 按照前台用户id删除
     * @param id
     */
    public void delete(Long id){
        accountDao.deleteById(id);
    }

    /**
     * 返回前台用户总数
     * @return
     */
    public long total(){
        return accountDao.count();
    }

    /**
     * 根据前台用户查询
     */
    public Account findByMobile(String moile){
        return  accountDao.findByMobile(moile);
    }


    /**
     * 更新前台用户的余额
     * @param account
     * @return
     */
    public void updateBalance(Account account){
         accountDao.updateBalance(account);
    }



    /**
     * 根据邮箱查询用户
     * @param  email
     */
    public Account findByEmail(String email){
        return accountDao.findByEmail(email);
    }

    /**
     * 更新前台用户的状态
     * @param id
     * @return
     */
    public int updateAccountStatus(Long id, int status){
        return accountDao.updateAccountStatus(id,status);
    }

}
