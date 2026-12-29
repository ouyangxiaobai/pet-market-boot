package com.yuanlrc.base.controller.home;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.constant.SessionConstant;
import com.yuanlrc.base.entity.common.Account;
import com.yuanlrc.base.entity.common.Order;
import com.yuanlrc.base.entity.common.OrderItem;
import com.yuanlrc.base.entity.common.PetGoods;
import com.yuanlrc.base.entity.home.Address;
import com.yuanlrc.base.entity.home.GoodsComment;
import com.yuanlrc.base.service.admin.PetGoodsService;
import com.yuanlrc.base.service.common.AccountService;
import com.yuanlrc.base.service.common.OrderItemService;
import com.yuanlrc.base.service.common.OrderService;
import com.yuanlrc.base.service.home.AddressService;
import com.yuanlrc.base.service.home.GoodsCollectService;
import com.yuanlrc.base.service.home.GoodsCommentService;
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
 * 个人中心 controller
 */
@RequestMapping("/home/personal")
@Controller
public class PersonalCenterController {

    @Autowired
    private AddressService addressService;

    @Autowired
    private AccountService accountService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private GoodsCollectService goodsCollectService;

    @Autowired
    private PetGoodsService petGoodsService;

    @Autowired
    private GoodsCommentService goodsCommentService;

    @Autowired
    private OrderItemService orderItemService;

    /**
     * 我的收货地址
     * @param model
     * @return
     */

    @GetMapping("/my_address")
    public String myAddress(Model model){
        model.addAttribute("addressList",addressService.findAll());

        return "/home/personal/my_address";
    }

    /**
     * 删除收货地址
     * @param id
     * @return
     */
    @GetMapping("/delete_address")
    public String deleteAddress(@RequestParam(name = "id")Long id){
        addressService.delete(id);
        return "redirect:my_address";
    }


    /***
     * 添加收货地址
     * @param address
     * @return
     */
    @ResponseBody
    @PostMapping("/add_address")
    public Result<Boolean> addAddress(Address address){
        CodeMsg validate = ValidateEntityUtil.validate(address);
        if(validate.getCode()!=CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }
        Account homeLoginedUser = SessionUtil.getHomeLoginedUser();
        address.setAccount(homeLoginedUser);
        if(addressService.save(address)==null){
            return Result.error(CodeMsg.HOME_ADDRESS_ADD_ERROR);
        }
        return Result.success(true);
    }


    /**
     * 我的个人信息
     * @param id
     * @return
     */
    @GetMapping("/personal_info")
    public String personalInfo(@RequestParam("id")Long id,Model model){
        Account account = accountService.find(id);
        model.addAttribute("account",account);
        return "/home/personal/personal_info";
    }

    /**
     * 保存个人信息
     * @param account
     * @param request
     * @return
     */
    @ResponseBody
    @PostMapping("/edit_personal")
    public Result<Boolean> editPersonalInfo(Account account,HttpServletRequest request){
        Account homeLoginedUser = SessionUtil.getHomeLoginedUser();
        String mobile = account.getMobile();
        String email = account.getEmail();
        if(StringUtils.isEmpty(mobile)){
            return Result.error(CodeMsg.HOME_ACCOUNT_PERSONAL_PHONE_ERROR);
        }
        if(StringUtils.isEmpty(email)){
            return Result.error(CodeMsg.HOME_ACCOUNT_PERSONAL_EMAIL_ERROR);
        }
        Account byMobile = accountService.findByMobile(account.getMobile());
        if(byMobile!=null){
            if(!byMobile.getId().equals(homeLoginedUser.getId())){
                return Result.error(CodeMsg.HOME_ACCOUNT_MOBILE_EXIST_ERROR);
            }
        }
        Account byEmail = accountService.findByEmail(account.getEmail());
        if(byEmail!=null){
            if(!byEmail.getId().equals(homeLoginedUser.getId())){
                return Result.error(CodeMsg.HOME_ACCOUNT_EMAIL_EXIST_ERROR);
            }
        }
        homeLoginedUser.setMobile(mobile);
        homeLoginedUser.setEmail(email);
        homeLoginedUser.setSex(account.getSex());
        homeLoginedUser.setHeadPic(account.getHeadPic());
        if(accountService.save(homeLoginedUser)==null){
            return Result.error(CodeMsg.HOME_ACCOUNT_PERSONAL_SAVE_ERROR);
        }
        SessionUtil.set(SessionConstant.SESSION_HOME_USER_LOGIN_KEY,homeLoginedUser);
        return Result.success(true);
    }

    /**
     * 充值金额操作
     * @param balance
     * @return
     */
    @ResponseBody
    @PostMapping("/recharge_amount")
    public Result<Boolean> rechargeAmount(@RequestParam("balance")BigDecimal balance){
        if(balance.compareTo(BigDecimal.ZERO)==-1){
            return Result.error(CodeMsg.HOME_ACCOUNT_AMOUNT_ERROR);
        }
        Account homeLoginedUser = SessionUtil.getHomeLoginedUser();
        BigDecimal currentBalance = homeLoginedUser.getBalance().add(balance);
        homeLoginedUser.setBalance(currentBalance);
        if(accountService.save(homeLoginedUser)==null){
            return Result.error(CodeMsg.HOME_ACCOUNT_RECHARGE_AMOUNT_ERROR);
        }
        return Result.success(true);
    }


    /**
     * 我的订单页面
     * @param model
     * @return
     */
    @GetMapping("/my_order")
    public String myOrder(Model model, PageBean<Order> pageBean,Order order){
        Account homeLoginedUser = SessionUtil.getHomeLoginedUser();
        order.setAccount(homeLoginedUser);
        PageBean<Order> orderPageBean = orderService.findList(order, pageBean);
        model.addAttribute("pageBean",orderPageBean);
        return "/home/personal/order_list";
    }

    /**
     * 删除订单
     * @param oid
     * @return
     */
    @ResponseBody
    @PostMapping("/delete_order")
    public Result<Boolean> deleteOrder(@RequestParam(name = "oid")Long oid){
        return   orderService.delete(oid);
    }


    /**
     * 我的收藏页面
     * @param model
     * @return
     */
    @GetMapping("/my_collect")
    public String myCollect(Model model){
        Account homeLoginedUser = SessionUtil.getHomeLoginedUser();
        model.addAttribute("collectList",goodsCollectService.findByAccountId(homeLoginedUser.getId()));
        return "/home/personal/my_collect";
    }

    /**
     * 删除我的收藏
     * @param id
     * @return
     */
    @GetMapping("/delete_collect")
    public String deleteCollect(@RequestParam(name = "id")Long id){
        goodsCollectService.delete(id);
        return "redirect:my_collect";
    }


    /**
     * 添加商品评论
     * @param goodsComment
     * @return
     */
    @ResponseBody
    @PostMapping("/add_goods_comment")
    public Result<Boolean> addPetGoodsComment(GoodsComment goodsComment,@RequestParam(name = "goodsId")Long goodsId,@RequestParam(name = "itemId")Long iteamId){
        PetGoods petGoods = petGoodsService.find(goodsId);
        if(petGoods==null){
            return Result.error(CodeMsg.ADMIN_PET_GOODS_ERROR);
        }
        Account homeLoginedUser = SessionUtil.getHomeLoginedUser();
        goodsComment.setAccount(homeLoginedUser);
        goodsComment.setPetGoods(petGoods);
        if(goodsCommentService.save(goodsComment)==null){
            return Result.error(CodeMsg.HOME_PETGOODS_COMMENT_ADD_ERROR);
        }
        OrderItem orderItem = orderItemService.find(iteamId);
        if(orderItem==null){
            return Result.error(CodeMsg.HOME_ORDER_NOT_EXIST_ERROR);
        }
        orderItemService.updateStatus(iteamId,OrderItem.COMMENT_OFF_STATUS);
        List<GoodsComment> byPetGoodsId = goodsCommentService.findByPetGoodsId(petGoods.getId());
        if(byPetGoodsId.size()>0){
            int sum = byPetGoodsId.stream().mapToInt(comment -> comment.getScore()).sum();
            int size = byPetGoodsId.size();
            petGoods.setRate(BigDecimal.valueOf(sum / size));
            if(petGoodsService.updateGoodsRate(petGoods.getId(),petGoods.getRate())<=0){
                return Result.error(CodeMsg.HOME_PETGOODS_COMMENT_ADD_ERROR);
            }
        }
        return Result.success(true);
    }

    /**
     * 修改密码
     * @param oldPassword
     * @param newPassword
     * @return
     */
    @ResponseBody
    @PostMapping("/edit_password")
    public Result<Boolean> editPassword(@RequestParam(name = "oldPassword")String oldPassword,@RequestParam(name = "newPassword")String newPassword){
        if(StringUtils.isEmpty(oldPassword)){
            return Result.error(CodeMsg.HOME_ACCOUNT_OLD_PASSWORD_ERROR);
        }
        if(StringUtils.isEmpty(newPassword)){
            return Result.error(CodeMsg.HOME_ACCOUNT_NEW_PASSWORD_ERROR);
        }
        Account homeLoginedUser = SessionUtil.getHomeLoginedUser();
        if(!homeLoginedUser.getPassword().equals(oldPassword)){
            return Result.error(CodeMsg.ADMIN_USER_UPDATE_PWD_ERROR);
        }
        homeLoginedUser.setPassword(newPassword);
        if(accountService.save(homeLoginedUser)==null){
            return Result.error(CodeMsg.HOME_ACCOUNT_PASSWORD_EDIT_ERROR);
        }
        SessionUtil.set(SessionConstant.SESSION_HOME_USER_LOGIN_KEY,homeLoginedUser);
        return Result.success(true);
    }
}
