package com.yuanlrc.base.controller.home;


import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.common.Account;
import com.yuanlrc.base.entity.common.GoodsPackage;
import com.yuanlrc.base.entity.common.Order;
import com.yuanlrc.base.service.common.GoodsPackageService;
import com.yuanlrc.base.service.common.OrderService;
import com.yuanlrc.base.service.common.ProblemService;
import com.yuanlrc.base.util.SessionUtil;
import com.yuanlrc.base.util.StringUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 我们的服务套餐Controller
 */
@RequestMapping("/home/offer")
@Controller
public class OfferController {

    @Autowired
    private ProblemService problemService;

    @Autowired
    private GoodsPackageService goodsPackageService;

    @Autowired
    private OrderService orderService;

    /**
     * 我们的服务页面
     * @param model
     * @return
     */
    @GetMapping("/list")
    public String list(Model model){
        model.addAttribute("problemList",problemService.findAll());
        model.addAttribute("goodsPackageList",goodsPackageService.findByStatus(GoodsPackage.GOODS_PACKAGE_STATUS_ON));
        return "/home/offer/list";
    }


    /**
     * 付款套餐
     * @param pid
     * @return
     */
    @ResponseBody
    @PostMapping("/package_topay")
    public Result<Long> packageToPay(@RequestParam(name = "pid")Long pid){
        Account homeLoginedUser = SessionUtil.getHomeLoginedUser();
        GoodsPackage goodsPackage = goodsPackageService.find(pid);
        Order order = new Order();
        order.setAccount(homeLoginedUser);
        order.setSn(StringUtil.randomNumber("sn"));
        order.setMoney(goodsPackage.getMoney());
        order.setGoodsNum(goodsPackage.getGoods().size());
        return orderService.addPackageGoodsOrder(order, goodsPackage);
    }
}
