package com.yuanlrc.base.entity.common;

import com.yuanlrc.base.entity.admin.BaseEntity;
import com.yuanlrc.base.entity.common.Account;
import com.yuanlrc.base.entity.common.PetGoods;
import com.yuanlrc.base.entity.home.Address;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.List;

/**
 * 订单实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_order")
@EntityListeners(AuditingEntityListener.class)
public class Order extends BaseEntity{

	public static int ORDER_STATUS_WAITING = 0;//待发货

	public static int ORDER_STATUS_SENT = 1;//已发货

	public static int ORDER_STATUS_FINISH = 2;//已完成

	private static final long serialVersionUID = 1L;

	@Column(name = "sn")
	private String sn;//订单编号

	@ManyToOne
	@JoinColumn(name="account_id")
	private Account account;//用户

	@ManyToOne
	@JoinColumn(name="address_id")
	private Address address;//收货地址

	@Column(name = "goods_num")
	private int goodsNum;//数量

	@Column(name = "money")
	private BigDecimal money;//订单总价

	@Column(name = "status")
	private int status=ORDER_STATUS_WAITING;//状态


	@Transient
	public List<OrderItem> orderItem;//订单项

	public List<OrderItem> getOrderItem() {
		return orderItem;
	}

	public void setOrderItem(List<OrderItem> orderItem) {
		this.orderItem = orderItem;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	public String getSn() {
		return sn;
	}

	public void setSn(String sn) {
		this.sn = sn;
	}

	public int getGoodsNum() {
		return goodsNum;
	}

	public void setGoodsNum(int goodsNum) {
		this.goodsNum = goodsNum;
	}

	public BigDecimal getMoney() {
		return money;
	}

	public void setMoney(BigDecimal money) {
		this.money = money;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public Account getAccount() {
		return account;
	}

	public void setAccount(Account account) {
		this.account = account;
	}


}
