package com.yuanlrc.base.entity.common;

import com.yuanlrc.base.entity.admin.BaseEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.math.BigDecimal;

/**
 * 订单项实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_order_item")
@EntityListeners(AuditingEntityListener.class)
public class OrderItem extends BaseEntity{
	private static final long serialVersionUID = 1L;

	public static final int COMMENT_ON_STATUS=0;//未评论
	public static final int COMMENT_OFF_STATUS=1;//已评论


	@ManyToOne
	@JoinColumn(name = "order_id")
	private Order order;//所属订单

	@ManyToOne
	@JoinColumn(name = "pet_goods_id")
	private PetGoods petGoods;//所属商品

	@Column(name = "num")
	private int num;//数量

	private BigDecimal money;//总金额

	@Column(name = "status",length = 2,nullable = false)
	private int status=COMMENT_ON_STATUS;//状态

	@Transient
	private Long goodsId; //商品id

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public Long getGoodsId() {
		return goodsId;
	}

	public void setGoodsId(Long goodsId) {
		this.goodsId = goodsId;
	}

	public Order getOrder() {
		return order;
	}

	public void setOrder(Order order) {
		this.order = order;
	}

	public PetGoods getPetGoods() {
		return petGoods;
	}

	public void setPetGoods(PetGoods petGoods) {
		this.petGoods = petGoods;
	}

	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}

	public BigDecimal getMoney() {
		return money;
	}

	public void setMoney(BigDecimal money) {
		this.money = money;
	}

	@Override
	public String toString() {
		return "OrderItem{" +
				"order=" + order +
				", petGoods=" + petGoods +
				", num=" + num +
				", money=" + money +
				", status=" + status +
				", goodsId=" + goodsId +
				'}';
	}
}
