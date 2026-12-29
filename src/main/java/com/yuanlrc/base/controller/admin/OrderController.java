package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.entity.common.Order;
import com.yuanlrc.base.entity.common.OrderItem;
import com.yuanlrc.base.service.common.OrderItemService;
import com.yuanlrc.base.service.common.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * 后台订单管理控制器
 * @author Administrator
 */
@RequestMapping("/admin/order")
@Controller
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderItemService orderItemService;

    /**
     * 分页查询订单列表
     * @param model
     * @param order
     * @param pageBean
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, Order order, PageBean<Order> pageBean) {
        model.addAttribute("title", "订单列表");
        model.addAttribute("pageBean", orderService.findAdminList(order, pageBean));
        model.addAttribute("sn", order.getSn()== null ? "" : order.getSn());
        return "/admin/order/list";
    }

    /**
     * 根据订单id查询订单项
     * @param oid
     * @return
     */
    @GetMapping("/getOrderItem")
    public String getOrderItem(@RequestParam(name = "oid")Long oid,Model model){
        List<OrderItem> byOrOrderId = orderItemService.findByOrOrderId(oid);
        model.addAttribute("orderItemList",byOrOrderId);
        return "/admin/order/get_order_item";
    }
}
