package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.common.Account;
import com.yuanlrc.base.service.common.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * 后台前台用户管理控制器
 *
 * @author Administrator
 */
@RequestMapping("/admin/account")
@Controller
public class AccountController {

    @Autowired
    private AccountService accountService;

    /**
     * 分页查询前台用户列表
     * @param model
     * @param account
     * @param pageBean
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, Account account, PageBean<Account> pageBean) {
        model.addAttribute("title", "前台用户列表");
        model.addAttribute("pageBean", accountService.findList(account, pageBean));
        model.addAttribute("username", account.getUsername() == null ? "" : account.getUsername());
        return "/admin/account/list";
    }

    /**
     * 编辑前台用户状态
     * @param account
     * @return
     */
    @ResponseBody
    @PostMapping("/edit")
    public Result<Boolean> edit(Account account){
        if(accountService.find(account.getId())==null){
            return Result.error(CodeMsg.HOME_ACCOUNT_NOT_EXIST_ERROR);
        }
        if(accountService.updateAccountStatus(account.getId(),account.getStatus())<=0){
            return Result.error(CodeMsg.ADMIN_ACCOUNT_STATUS_ERROR);
        }
        return Result.success(true);
    }
}
