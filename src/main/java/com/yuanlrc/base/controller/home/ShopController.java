package com.yuanlrc.base.controller.home;


import com.alibaba.fastjson.JSONArray;
import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.common.*;
import com.yuanlrc.base.entity.home.Address;
import com.yuanlrc.base.entity.home.GoodsCart;
import com.yuanlrc.base.service.admin.PetCategoryService;
import com.yuanlrc.base.service.admin.PetGoodsService;
import com.yuanlrc.base.service.common.AccountService;
import com.yuanlrc.base.service.common.OrderItemService;
import com.yuanlrc.base.service.common.OrderService;
import com.yuanlrc.base.service.home.AddressService;
import com.yuanlrc.base.service.home.GoodsCartService;
import com.yuanlrc.base.service.home.GoodsCollectService;
import com.yuanlrc.base.service.home.GoodsCommentService;
import com.yuanlrc.base.util.SessionUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

/**
 * 商品Controller
 */
@RequestMapping("/home/shop")
@Controller
public class ShopController {

    @Autowired
    private PetCategoryService petCategoryService;

    @Autowired
    private PetGoodsService petGoodsService;

    @Autowired
    private GoodsCollectService goodsCollectService;

    @Autowired
    private GoodsCartService goodsCartService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderItemService orderItemService;

    @Autowired
    private AddressService addressService;

    @Autowired
    private AccountService accountService;

    @Autowired
    private GoodsCommentService goodsCommentService;

    /**
     * 商品列表
     * @param model
     * @param petGoods
     * @param pageBean
     * @return
     */
    @GetMapping("/list")
    public String shopList(Model model, PetGoods petGoods, PageBean<PetGoods> pageBean){
        petGoods.setStatus(1);
        PageBean<PetGoods> list = petGoodsService.findList(petGoods, pageBean);
        model.addAttribute("title", "商品列表");
        model.addAttribute("pageBean", list);
        model.addAttribute("petGoods",petGoods);
        model.addAttribute("petCategoryList",petCategoryService.findByStatus(PetCategory.CATEGORY_STATUS_ENABLE));
        model.addAttribute("findTop6List",petGoodsService.findTop6ByOrderByCreateTime(PetGoods.PET_GOODS_STATUS_ENABLE));
        model.addAttribute("shopCount", petCategoryService.findByCount());
        return "/home/shop/list";
    }

    /**
     * 商品详情
     * @param id
     * @return
     */
    @GetMapping("/shop_detail")
    public String shopDetail(@RequestParam("id")Long id,Model model){
        PetGoods petGoods = petGoodsService.find(id);
        petGoods.setView(petGoods.getView()+1);
        petGoodsService.save(petGoods);
        model.addAttribute("top4",petGoodsService.findTop4ByOrderByViewDesc(PetGoods.PET_GOODS_STATUS_ENABLE));
        model.addAttribute("petGoods",petGoodsService.find(id));
        Account homeLoginedUser = SessionUtil.getHomeLoginedUser();
        if(homeLoginedUser!=null){
            model.addAttribute("collect",goodsCollectService.findByAccountIdAndPetGoodsId(homeLoginedUser.getId(),id));
        }
        model.addAttribute("commentList",goodsCommentService.findByPetGoodsId(id));
        return "/home/shop/detail";
    }

    /**
     * 添加购物车操作
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/add_cart")
    public Result<Boolean> AddCart(@RequestParam(name = "id")Long id,@RequestParam(name = "cartNumber")int cartNumber){
        Account homeLoginedUser = SessionUtil.getHomeLoginedUser();
        PetGoods petGoods = petGoodsService.find(id);
        if(petGoods==null){
            return Result.error(CodeMsg.ADMIN_PET_GOODS_ID_ERROR);
        }
        if(petGoods.getStock()<cartNumber){
            return Result.error(CodeMsg.HOME_GOODS_OUT_OF_STOCK_ERROR);
        }
        GoodsCart byAccountIdAndPetGoodsId = goodsCartService.findByAccountIdAndPetGoodsId(homeLoginedUser.getId(), id);
        if(byAccountIdAndPetGoodsId!=null){
            return Result.error(CodeMsg.HOME_GOODS_CART_EXIST_ERROR);
        }
        GoodsCart goodsCart = new GoodsCart();
        goodsCart.setAccount(homeLoginedUser);
        goodsCart.setPetGoods(petGoods);
        goodsCart.setNum(cartNumber);
        BigDecimal price = petGoods.getPrice();
        BigDecimal multiply = price.multiply(BigDecimal.valueOf(cartNumber));
        goodsCart.setPrice(multiply);
        //生成购物车数据
        if(goodsCartService.save(goodsCart)==null){
            return Result.error(CodeMsg.HOME_CART_ADD_ERROR);
        }
        //根据用户id查询一下购物车 看看是否已经存在其他商品 并且购物车其他商品的信息 商品的信息和数量
        List<GoodsCart> cartList = goodsCartService.findByAccountId(homeLoginedUser.getId());
        BigDecimal reduce = cartList.stream().map(cart -> cart.getPrice()).reduce(BigDecimal.ZERO, BigDecimal::add);
        SessionUtil.set("cartTotal",reduce);
        SessionUtil.set("cartList",cartList);
        return Result.success(true);
    }

    /**
     * 我的购物车
     * @return
     */
    @GetMapping("/cart_page")
    public String cartPage(GoodsCart goodsCart,Model model,PageBean<GoodsCart> pageBean){
        Account homeLoginedUser = SessionUtil.getHomeLoginedUser();
        goodsCart.setAccount(homeLoginedUser);
        model.addAttribute("cartList", goodsCartService.findByAccountId(homeLoginedUser.getId()));
        model.addAttribute("title","我的购物车");
        List<GoodsCart> cartList = goodsCartService.findByAccountId(homeLoginedUser.getId());
        BigDecimal reduce = cartList.stream().map(cart -> cart.getPrice()).reduce(BigDecimal.ZERO, BigDecimal::add);
        SessionUtil.set("cartTotal",reduce);
        SessionUtil.set("cartList",cartList);
        return "/home/shop/cart_page";
    }

    /**
     * 删除购物车中商品
     * @param id
     * @return
     */
    @GetMapping("/delete_cart")
    public String deleteCart(@RequestParam("id")Long id){
        goodsCartService.delete(id);
        return "redirect:cart_page";
    }


    /**
     * 购物车去购买操作
     * @param order
     * @param orderItemed
     * @return
     */
    @ResponseBody
    @PostMapping("/to_buy")
    public Result<Long> toBuy(Order order,@RequestParam(name = "orderItemed")String orderItemed){
        //虽然这里用的是String接收的前台数据 但是我还是要把它转换成数组
        //就要用到alibaba的JSONArray转换一下   JSONArray.parseArray(第一个参数传json字符串,第二个参数传对象 这个对象就是你接收数据的对象)
        List<OrderItem> orderItems = JSONArray.parseArray(orderItemed, OrderItem.class);
        return orderService.addOrderAndOrderItem(order,orderItems);
    }

    /**
     * 订单付款页面
     * @param oid
     * @param model
     * @return
     */
    @GetMapping("/checkout")
    public String checkoutGoods(@RequestParam(name = "oid")Long oid,Model model){
        Order order = orderService.find(oid);
        List<OrderItem> orderItemList = orderItemService.findByOrOrderId(oid);
        model.addAttribute("orderItemList",orderItemList);
        model.addAttribute("order",order);
        model.addAttribute("title","订单付款页面");
        Account homeLoginedUser = SessionUtil.getHomeLoginedUser();
        model.addAttribute("addressList",addressService.findByAccountId(homeLoginedUser.getId()));
        return "/home/shop/checkout";
    }

    /***
     * 付款操作
     * @param orderId
     * @param addressId
     * @return
     */
    @ResponseBody
    @PostMapping("/to_pay_order")
    public Result<Boolean> toPayOrder(@RequestParam(name = "orderId")Long orderId,@RequestParam(name="addressId")Long addressId){

        //查询订单 根据订单id
        Order order = orderService.find(orderId);
        if(order==null){
            return Result.error(CodeMsg.HOME_ORDER_NOT_EXIST_ERROR);
        }
        //根据收货地址id 查询收货地址
        Address address = addressService.find(addressId);
        if(address==null){
            return Result.error(CodeMsg.HOME_ADDRESS_NOT_EXIST_ERROR);
        }
        //获取当前登录对象
        Account homeLoginedUser = SessionUtil.getHomeLoginedUser();
        //扣除当前用户的余额  如果不足的话会提示 余额不足
        BigDecimal subtract = homeLoginedUser.getBalance().subtract(order.getMoney());
        if(subtract.compareTo(BigDecimal.ZERO)==-1){
            return Result.error(CodeMsg.HOME_ACCOUNT_BALANCE_ERROR);
        }
        order.setAddress(address);
        //把订单状态 变为已发货状态
        order.setStatus(Order.ORDER_STATUS_SENT);
        //更新用户余额 减少后的余额
        homeLoginedUser.setBalance(subtract);
        return  orderService.toPayOrder(order, homeLoginedUser);
    }
}
