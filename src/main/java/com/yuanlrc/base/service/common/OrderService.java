package com.yuanlrc.base.service.common;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.dao.admin.PetGoodsDao;
import com.yuanlrc.base.dao.common.AccountDao;
import com.yuanlrc.base.dao.common.OrderDao;
import com.yuanlrc.base.dao.common.OrderItemDao;
import com.yuanlrc.base.dao.home.GoodsCartDao;
import com.yuanlrc.base.entity.common.*;
import com.yuanlrc.base.util.SessionUtil;
import com.yuanlrc.base.util.StringUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.util.List;

/**
 * 订单Service
 */
@Service
public class OrderService {
    @Autowired
    private OrderDao orderDao;

    @Autowired
    private PetGoodsDao goodsDao;

    @Autowired
    private OrderItemDao orderItemDao;

    @Autowired
    private GoodsCartDao goodsCartDao;

    @Autowired
    private AccountDao accountDao;

    @Autowired
    private PetGoodsDao petGoodsDao;

    /**
     * 根据订单id查询
     * @param id
     * @return
     */
    public Order find(Long id){
        return orderDao.find(id);
    }



    /**
     * 订单添加/编辑操作
     * @param order
     * @return
     */
    public Order save(Order order){
        return orderDao.save(order);
    }



    /**
     * 按照订单id删除
     * @param oid
     */
    @Transactional
    public Result<Boolean> delete(Long oid){
        try{
            orderItemDao.deleteByOrderId(oid);
            orderDao.deleteById(oid);
            return Result.success(true);
        }catch (Exception e){
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return Result.error(CodeMsg.HOME_ORDER_DELETE_ERROR);
        }
    }

    /**
     * 返回订单总数
     * @return
     */
    public long total(){
        return orderDao.count();
    }


    /**
     * 分页多条件订单查询
     * @param order
     * @param pageBean
     * @return
     */
    public PageBean<Order> findList(Order order, PageBean<Order> pageBean){
        Specification<Order> specification = new Specification<Order>() {
            @Override
            public Predicate toPredicate(Root<Order> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                Predicate predicate = criteriaBuilder.equal(root.get("account").get("id"),order.getAccount().getId());
                return predicate;
            }
        };
        Sort desc =Sort.by(Sort.Direction.DESC,"createTime");
        Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1, pageBean.getPageSize(),desc);
        Page<Order> findAll = orderDao.findAll(specification, pageable);
        List<Order> content = findAll.getContent();
        for(Order o:content){
            Long id = o.getId();
            List<OrderItem> orderItemList = orderItemDao.findByOrderId(id);
            o.setOrderItem(orderItemList);
        }
        pageBean.setContent(content);
        pageBean.setTotal(findAll.getTotalElements());
        pageBean.setTotalPage(findAll.getTotalPages());
        return pageBean;
    }
    /**
     * 分页查询订单列表
     * @param order
     * @param pageBean
     * @return
     */
    public PageBean<Order> findAdminList(Order order, PageBean<Order> pageBean){
        ExampleMatcher withMatcher = ExampleMatcher.matching().withMatcher("sn", ExampleMatcher.GenericPropertyMatchers.contains());
        withMatcher = withMatcher.withIgnorePaths("status","goodsNum","money");
        Example<Order> example = Example.of(order, withMatcher);
        Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1, pageBean.getPageSize());
        Page<Order> findAll = orderDao.findAll(example, pageable);
        pageBean.setContent(findAll.getContent());
        pageBean.setTotal(findAll.getTotalElements());
        pageBean.setTotalPage(findAll.getTotalPages());
        return pageBean;
    }

    /**
     * 添加订单和订单项
     * @param order
     * @param orderItemList
     * @return
     */
    @Transactional
    public Result<Long> addOrderAndOrderItem(Order order, List<OrderItem> orderItemList){
        Account homeLoginedUser = SessionUtil.getHomeLoginedUser();
        order.setSn(StringUtil.randomNumber("sn"));
        order.setAccount(homeLoginedUser);
        try{
            Order save = orderDao.save(order);
            for(OrderItem orders:orderItemList){
                orders.setOrder(save);
                PetGoods petGoods = goodsDao.find(orders.getGoodsId());
                orders.setPetGoods(petGoods);
                orderItemDao.save(orders);
                goodsCartDao.deleteByPetGoodsId(orders.getGoodsId());
                int stock = petGoods.getStock();
                int num = orders.getNum();
                int numbers = stock - num;
                goodsDao.updateGoodsStock(numbers,petGoods.getId());
            }
            return Result.success(order.getId());
        }catch (Exception e){
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return Result.error(CodeMsg.HOME_ORDER_ADD_ERROR);
        }

    }

    /**
     * 添加套餐订单和订单项
     * @param order
     * @param goodsPackage
     * @return
     */
    @Transactional
    public Result<Long> addPackageGoodsOrder(Order order, GoodsPackage goodsPackage){
        try{
            Order save = orderDao.save(order);
            for(PetGoods petGoods:goodsPackage.getGoods()){
                OrderItem orderItem = new OrderItem();
                orderItem.setOrder(save);
                orderItem.setPetGoods(petGoods);
                orderItem.setMoney(petGoods.getPrice());
                orderItem.setNum(1);
                orderItemDao.save(orderItem);
                int stock = petGoods.getStock();
                int numbers = stock - 1;
                goodsDao.updateGoodsStock(numbers,petGoods.getId());
            }
            return Result.success(order.getId());
        }catch (Exception e){
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return Result.error(CodeMsg.HOME_ORDER_ADD_ERROR);
        }

    }

    /**
     * 更新订单状态和收货地址 更新用户余额
     * @param order
     * @param account
     * @return
     */
    @Transactional
    public Result<Boolean> toPayOrder(Order order,Account account){
        try{
            orderDao.save(order);
            accountDao.save(account);
            List<OrderItem> byOrderId = orderItemDao.findByOrderId(order.getId());
            for(OrderItem o:byOrderId){
                int num = o.getNum();
                PetGoods petGoods = o.getPetGoods();
                petGoods.setDeal(petGoods.getDeal()+num);
                petGoodsDao.save(petGoods);
            }
            return Result.success(true);
        }catch (Exception e){
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return Result.error(CodeMsg.HOME_ORDER_TO_PAY_ERROR);
        }
    }


    /**
     * 根据用户id查询订单列表
     * @param accountId
     * @return
     */
    public List<Order> findByAccountId(Long accountId){
        return orderDao.findByAccountId(accountId);
    }

}
