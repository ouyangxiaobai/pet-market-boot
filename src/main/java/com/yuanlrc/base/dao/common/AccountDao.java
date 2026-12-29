package com.yuanlrc.base.dao.common;

import com.yuanlrc.base.entity.common.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;

/**
 * 前台用户数据库处理层
 * @author Administrator
 *
 */
@Repository
public interface AccountDao extends JpaRepository<Account, Long> {

    /**
     * 按照用户名查找用户信息
     * @param username
     * @return
     */
    public Account findByUsername(String username);

    /**
     * 根据用户id查询
     * @param id
     * @return
     */
    @Query("select u from Account u where id = :id")
    public Account find(@Param("id") Long id);

    /**
     * 根据用户的手机号
     * @param mobile
     * @return
     */
    Account findByMobile(@Param("mobile") String mobile);

    /**
     * 更新前台用户的余额
     * @param account
     * @return
     */
    @Transactional
    @Modifying
    @Query("update Account  set balance=:#{#account.balance} where id=:#{#account.id}")
    void updateBalance(Account account);

    /**
     * 更新前台用户的状态
     * @param id
     * @return
     */
    @Transactional
    @Modifying
    @Query("update Account  set status=:status where id=:id")
    int updateAccountStatus(@Param("id") Long id,@Param("status") int status);

    /**
     * 根据邮箱查询用户
     * @param  email
     */
    public Account findByEmail(@Param("email") String email);
}
