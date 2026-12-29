package com.yuanlrc.base.entity.home;

import com.yuanlrc.base.annotion.ValidateEntity;
import com.yuanlrc.base.entity.admin.BaseEntity;
import com.yuanlrc.base.entity.common.Account;
import com.yuanlrc.base.entity.common.PetGoods;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

/**
 * 商品收藏实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_goods_collect")
@EntityListeners(AuditingEntityListener.class)
public class GoodsCollect extends BaseEntity{


	private static final long serialVersionUID = 1L;

	@ManyToOne
	@JoinColumn(name="account_id")
	private Account account;//用户

	@ManyToOne
	@JoinColumn(name="pet_goods_id")
	private PetGoods petGoods;//商品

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
