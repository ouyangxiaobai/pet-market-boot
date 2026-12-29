package com.yuanlrc.base.entity.common;

import com.yuanlrc.base.annotion.ValidateEntity;
import com.yuanlrc.base.entity.admin.BaseEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.List;

/**
 * 商品套餐实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_goods_package")
@EntityListeners(AuditingEntityListener.class)
public class GoodsPackage extends BaseEntity{

	private static final long serialVersionUID = 1L;

	public static final int GOODS_PACKAGE_STATUS_ON=0; //上架
	public static final int GOODS_PACKAGE_STATUS_OFF=1;//下架


	@ValidateEntity(required = true,errorRequiredMsg = "请填写标题")
	@Column(name = "title",nullable = false,length = 32)
	private String title;//标题

	@Column(name = "money")
	private BigDecimal money;//套餐总价

	@ManyToMany
	@JoinTable(name = "goods_package")
	private List<PetGoods> goods; //多个商品


	@Column(name = "status")
	private int status=GOODS_PACKAGE_STATUS_ON;//状态

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public BigDecimal getMoney() {
		return money;
	}

	public void setMoney(BigDecimal money) {
		this.money = money;
	}

	public List<PetGoods> getGoods() {
		return goods;
	}

	public void setGoods(List<PetGoods> goods) {
		this.goods = goods;
	}

	@Override
	public String toString() {
		return "GoodsPackage{" +
				"title='" + title + '\'' +
				", money=" + money +
				", goods=" + goods +
				'}';
	}
}
