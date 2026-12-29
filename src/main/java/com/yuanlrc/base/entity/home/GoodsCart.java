package com.yuanlrc.base.entity.home;

import com.yuanlrc.base.entity.admin.BaseEntity;
import com.yuanlrc.base.entity.common.Account;
import com.yuanlrc.base.entity.common.PetGoods;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.math.BigDecimal;

/**
 * 购物车实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_goods_cart")
@EntityListeners(AuditingEntityListener.class)
public class GoodsCart extends BaseEntity{


	private static final long serialVersionUID = 1L;

	@ManyToOne
	@JoinColumn(name="account_id")
	private Account account;//用户

	@ManyToOne
	@JoinColumn(name="pet_goods_id")
	private PetGoods petGoods;//商品

	@Column(name = "num")
	private int num;//数量


	@Column(name = "price")
	private BigDecimal price;//价格


	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}

	public Account getAccount() {
		return account;
	}

	public void setAccount(Account account) {
		this.account = account;
	}

	public PetGoods getPetGoods() {
		return petGoods;
	}

	public void setPetGoods(PetGoods petGoods) {
		this.petGoods = petGoods;
	}
}
