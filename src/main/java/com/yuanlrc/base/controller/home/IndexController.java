package com.yuanlrc.base.controller.home;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.constant.SessionConstant;
import com.yuanlrc.base.entity.common.Account;
import com.yuanlrc.base.entity.common.PetGoods;
import com.yuanlrc.base.entity.home.GoodsCart;
import com.yuanlrc.base.service.admin.PetGoodsService;
import com.yuanlrc.base.service.common.AccountService;
import com.yuanlrc.base.service.home.GoodsCartService;
import com.yuanlrc.base.util.SessionUtil;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.util.List;

/**
 * 宠物店首页Controller
 */
@RequestMapping("/home/index")
@Controller
public class IndexController {

    @Autowired
    private AccountService accountService;

    @Autowired
    private GoodsCartService goodsCartService;

    @Autowired
    private PetGoodsService petGoodsService;


    /**
     * 首页页面
     * @param model
     * @return
     */
    @RequestMapping("/index")
    public String index(Model model){
        //最新产品 获取的是 根据创建时间对商品进行排序 如果创建时间越近 说明发布的越晚 也就是最新的
        model.addAttribute("newGoodsList",petGoodsService.findTop3ByOrderByCreateTimeDesc(PetGoods.PET_GOODS_STATUS_ENABLE));
        model.addAttribute("dealGoodsList",petGoodsService.findTop9ByStatusOrderByDealDesc(PetGoods.PET_GOODS_STATUS_ENABLE));
        return "home/index/index";
    }


    /**
     * 登录和注册页面
     * @return
     */
    @GetMapping("/login")
    public String login(){
        return "home/index/login";
    }

    /**
     * 注册操作
     * @param account
     * @param cpacha
     * @return
     */
    @ResponseBody
    @PostMapping("/register")
    public Result<Boolean> register(Account account, String cpacha, HttpServletRequest request){
        //用统一验证实体方法验证是否合法
        CodeMsg validate = ValidateEntityUtil.validate(account);
        if(validate.getCode() != CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }
        if(accountService.findByUsername(account.getUsername())!=null){
            return Result.error(CodeMsg.HOME_ACCOUNT_USERNAME_EXIST_ERROR);
        }
        if(accountService.findByMobile(account.getMobile())!=null){
            return Result.error(CodeMsg.HOME_ACCOUNT_MOBILE_EXIST_ERROR);
        }
        if(accountService.findByEmail(account.getEmail())!=null){
            return Result.error(CodeMsg.HOME_ACCOUNT_EMAIL_EXIST_ERROR);
        }
        Object home_register = request.getSession().getAttribute("home_register");
        if(home_register == null){
            return Result.error(CodeMsg.SESSION_EXPIRED);
        }
        //表示session未失效，进一步判断用户填写的验证码是否正确
        if(!cpacha.equalsIgnoreCase(home_register.toString())){
            return Result.error(CodeMsg.CPACHA_ERROR);
        }
        if( accountService.save(account)==null){
            return Result.error(CodeMsg.HOME_ACCOUNT_REGISTER_ADD_ERROR);
        }
        request.getSession().setAttribute("home_register","");
        return Result.success(true);
    }

    /**
     * 登录操作
     * @param username
     * @param password
     * @param cpacha
     * @return
     */
    @ResponseBody
    @PostMapping("/login")
    public Result<Boolean> login(@RequestParam(name = "username")String username,@RequestParam(name = "password")String password,@RequestParam("cpacha")String cpacha,HttpServletRequest request){
        if(StringUtils.isEmpty(username)){
            return Result.error(CodeMsg.HOME_ACCOUNT_USERNAME_NOT_EXIST_ERROR);
        }
        if(StringUtils.isEmpty(password)){
            return Result.error(CodeMsg.HOME_ACCOUNT_PASSWORD_NOT_EXIST_ERROR);
        }
        Object home_login = request.getSession().getAttribute("home_login");
        if(home_login == null){
            return Result.error(CodeMsg.SESSION_EXPIRED);
        }
        //表示session未失效，进一步判断用户填写的验证码是否正确
        if(!cpacha.equalsIgnoreCase(home_login.toString())){
            return Result.error(CodeMsg.CPACHA_ERROR);
        }
        //验证通过 开始查询数据库
        Account byUsername = accountService.findByUsername(username);
        if(byUsername==null){
            return Result.error(CodeMsg.ADMIN_USERNAME_NO_EXIST);
        }
        if(!byUsername.getPassword().equals(password)){
            return Result.error(CodeMsg.ADMIN_PASSWORD_ERROR);
        }
        if(byUsername.getStatus()==Account.HOME_ACCOUNT_STATUS_UNABLE){
            return Result.error(CodeMsg.ADMIN_USER_UNABLE);
        }
        SessionUtil.set(SessionConstant.SESSION_HOME_USER_LOGIN_KEY,byUsername);
        SessionUtil.set("home_login","");
        List<GoodsCart> cartList = goodsCartService.findByAccountId(byUsername.getId());
        BigDecimal reduce = cartList.stream().map(cart -> cart.getPrice()).reduce(BigDecimal.ZERO, BigDecimal::add);
        SessionUtil.set("cartTotal",reduce);
        SessionUtil.set("cartList",cartList);
        return Result.success(true);
    }

    /**
     * 注销
     * @param request
     * @return
     */
    @GetMapping("/logout")
    public String logout(HttpServletRequest request){
        SessionUtil.set(SessionConstant.SESSION_HOME_USER_LOGIN_KEY,null);
        return "redirect:index";
    }

    /**
     * 找回密码
     * @param account
     * @return
     */
    @ResponseBody
    @PostMapping("/forget_password")
    public Result<Boolean> forgetPassword(Account account){
        if(StringUtils.isEmpty(account.getEmail())){
            return Result.error(CodeMsg.HOME_ACCOUNT_EMAIL_NOT_EXIST_ERROR);
        }
        if(StringUtils.isEmpty(account.getMobile())){
            return Result.error(CodeMsg.HOME_ACCOUNT_MOBILE_NOT_EXIST_ERROR);
        }
        Account findByAccount = accountService.findByMobile(account.getMobile());
        if(findByAccount==null){
            return Result.error(CodeMsg.HOME_ACCOUNT_MOBILE_NOT_EXIST_ERROR);
        }
        if(!findByAccount.getEmail().equals(account.getEmail())){
            return Result.error(CodeMsg.HOME_ACCOUNT_EMAIL_NOT_EXIST_ERROR);
        }
        //如果都满足条件修改密码
        findByAccount.setPassword(account.getPassword());
        if(accountService.save(findByAccount)==null){
            return Result.error(CodeMsg.HOME_ACCOUNT_EDIT_PASSWORD_ERROR);
        }
        return Result.success(true);
    }
}
